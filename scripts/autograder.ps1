$ErrorActionPreference = 'Stop'
$jar = Join-Path $PSScriptRoot '../dist/autograder-x-cli.jar'
& java -jar $jar @args
exit $LASTEXITCODE
