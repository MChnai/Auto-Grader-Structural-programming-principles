param(
    [ValidateSet('check','list','validate','grade')][string]$Mode = 'grade',
    [string]$Variants = 'all',
    [string[]]$Only = @(),
    [ValidateSet('json','yaml','both')][string]$ProblemFormat = 'json'
)
$ErrorActionPreference = 'Stop'
$ProjectRoot = Split-Path -Parent $PSScriptRoot
$RunnerArgs = @((Join-Path $PSScriptRoot 'course.py'), $Mode, '--variants', $Variants, '--problem-format', $ProblemFormat)
if ($Only.Count -gt 0) { $RunnerArgs += '--only'; $RunnerArgs += $Only }
& python @RunnerArgs
if ($LASTEXITCODE -ne 0) { throw "V2 runner exit $LASTEXITCODE. Xem summary va logs." }
