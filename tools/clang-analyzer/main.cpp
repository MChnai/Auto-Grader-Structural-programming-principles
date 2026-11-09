#include "clang/AST/RecursiveASTVisitor.h"
#include "clang/Analysis/CFG.h"
#include "clang/Frontend/CompilerInstance.h"
#include "clang/Frontend/FrontendActions.h"
#include "clang/Tooling/CommonOptionsParser.h"
#include "clang/Tooling/Tooling.h"
#include "llvm/Support/CommandLine.h"
#include "llvm/Support/JSON.h"
#include "llvm/Support/raw_ostream.h"
using namespace clang;
static llvm::cl::OptionCategory Category("AutoGrader Clang options");
static llvm::json::Array Functions, Calls, Diagnostics;
static llvm::json::Object location(const SourceManager &sm, SourceLocation loc)
{
    loc = sm.getExpansionLoc(loc);
    if (loc.isInvalid())
        return {};
    auto p = sm.getPresumedLoc(loc);
    if (p.isInvalid())
        return {};
    return llvm::json::Object{
        {"file", p.getFilename()},
        {"line", static_cast<int64_t>(p.getLine())},
        {"column", static_cast<int64_t>(p.getColumn())}};
}
struct Counts : RecursiveASTVisitor<Counts>
{
    int64_t loops = 0, branches = 0, pointers = 0, complexity = 1, calls = 0, maxDepth = 0, depth = 0;
    bool TraverseStmt(Stmt *s)
    {
        if (!s)
            return true;
        bool nest = isa<ForStmt>(s) || isa<WhileStmt>(s) || isa<DoStmt>(s) || isa<IfStmt>(s) || isa<SwitchStmt>(s);
        if (nest)
        {
            depth++;
            maxDepth = std::max(maxDepth, depth);
        }
        bool ok = RecursiveASTVisitor<Counts>::TraverseStmt(s);
        if (nest)
            depth--;
        return ok;
    }
    bool VisitForStmt(ForStmt *)
    {
        loops++;
        complexity++;
        return true;
    }
    bool VisitWhileStmt(WhileStmt *)
    {
        loops++;
        complexity++;
        return true;
    }
    bool VisitDoStmt(DoStmt *)
    {
        loops++;
        complexity++;
        return true;
    }
    bool VisitIfStmt(IfStmt *)
    {
        branches++;
        complexity++;
        return true;
    }
    bool VisitCaseStmt(CaseStmt *)
    {
        branches++;
        complexity++;
        return true;
    }
    bool VisitConditionalOperator(ConditionalOperator *)
    {
        branches++;
        complexity++;
        return true;
    }
    bool VisitBinaryOperator(BinaryOperator *b)
    {
        if (b->getOpcode() == BO_LAnd || b->getOpcode() == BO_LOr)
            complexity++;
        return true;
    }
    bool VisitVarDecl(VarDecl *v)
    {
        if (v->getType()->isPointerType())
            pointers++;
        return true;
    }
    bool VisitCallExpr(CallExpr *)
    {
        calls++;
        return true;
    }
};
struct Visitor : RecursiveASTVisitor<Visitor>
{
    ASTContext &ctx;
    explicit Visitor(ASTContext &ctx) : ctx(ctx) {}
    bool VisitFunctionDecl(FunctionDecl *f)
    {
        auto &sm = ctx.getSourceManager();
        if (!f->isThisDeclarationADefinition() || !f->hasBody() || !sm.isInMainFile(sm.getExpansionLoc(f->getLocation())))
            return true;
        Counts c;
        c.TraverseStmt(f->getBody());
        llvm::json::Array nodes, edges;
        auto cfg = CFG::buildCFG(f, f->getBody(), &ctx, CFG::BuildOptions());
        if (cfg)
        {
            for (const auto *b : *cfg)
            {
                nodes.push_back(llvm::json::Object{{"id", static_cast<int64_t>(b->getBlockID())}, {"entry", b == &cfg->getEntry()}, {"exit", b == &cfg->getExit()}, {"elements", static_cast<int64_t>(b->size())}});
                for (auto i = b->succ_begin(); i != b->succ_end(); ++i)
                {
                    const CFGBlock *succ = i->getReachableBlock();
                    if (succ)
                        edges.push_back(llvm::json::Object{{"from", static_cast<int64_t>(b->getBlockID())}, {"to", static_cast<int64_t>(succ->getBlockID())}});
                }
            }
        }
        Functions.push_back(llvm::json::Object{{"name", f->getQualifiedNameAsString()}, {"returnType", f->getReturnType().getAsString()}, {"source", location(sm, f->getLocation())}, {"end", location(sm, f->getEndLoc())}, {"loops", c.loops}, {"branches", c.branches}, {"pointerVariables", c.pointers}, {"maxControlNesting", c.maxDepth}, {"complexity", c.complexity}, {"callCount", c.calls}, {"cfgStatus", cfg ? "SUPPORTED" : "UNSUPPORTED"}, {"cfgNodes", std::move(nodes)}, {"cfgEdges", std::move(edges)}});
        return true;
    }
    bool VisitCallExpr(CallExpr *call)
    {
        auto &sm = ctx.getSourceManager();
        if (!sm.isInMainFile(sm.getExpansionLoc(call->getExprLoc())))
            return true;
        auto *callee = call->getDirectCallee();
        Calls.push_back(llvm::json::Object{{"callee", callee ? callee->getQualifiedNameAsString() : "UNKNOWN_INDIRECT"}, {"source", location(sm, call->getExprLoc())}, {"status", callee ? "DIRECT" : "PARTIAL"}});
        return true;
    }
};
struct Consumer : ASTConsumer
{
    void HandleTranslationUnit(ASTContext &ctx) override
    {
        Visitor v(ctx);
        v.TraverseDecl(ctx.getTranslationUnitDecl());
    }
};
struct Action : ASTFrontendAction
{
    std::unique_ptr<ASTConsumer> CreateASTConsumer(CompilerInstance &, llvm::StringRef) override { return std::make_unique<Consumer>(); }
};
struct DiagnosticCollector : DiagnosticConsumer
{
    void HandleDiagnostic(DiagnosticsEngine::Level level, const Diagnostic &info) override
    {
        DiagnosticConsumer::HandleDiagnostic(level, info);
        llvm::SmallString<256> text;
        info.FormatDiagnostic(text);
        llvm::json::Object d{{"id", static_cast<int64_t>(info.getID())}, {"level", static_cast<int64_t>(level)}, {"message", text.str().str()}, {"confidence", "OBSERVED_COMPILER_DIAGNOSTIC"}};
        if (info.hasSourceManager())
            d["source"] = location(info.getSourceManager(), info.getLocation());
        Diagnostics.push_back(std::move(d));
    }
};
int main(int argc, const char **argv)
{
    auto parser = tooling::CommonOptionsParser::create(argc, argv, Category);
    if (!parser)
    {
        llvm::errs() << llvm::toString(parser.takeError());
        return 2;
    }
    tooling::ClangTool tool(parser->getCompilations(), parser->getSourcePathList());
    DiagnosticCollector diag;
    tool.setDiagnosticConsumer(&diag);
    int code = tool.run(tooling::newFrontendActionFactory<Action>().get());
    llvm::json::Object result{{"schemaVersion", 1}, {"toolVersion", "autograder-clang-1"}, {"status", code == 0 ? "SUPPORTED" : "PARTIAL"}, {"complexityDefinition", "1 + if + for + while + do + case + ternary + logical && and ||"}, {"functions", std::move(Functions)}, {"calls", std::move(Calls)}, {"diagnostics", std::move(Diagnostics)}};
    llvm::outs() << llvm::formatv("{0:2}", llvm::json::Value(std::move(result))) << "\n";
    return code;
}
