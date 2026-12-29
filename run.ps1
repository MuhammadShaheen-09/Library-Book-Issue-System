Set-Location $PSScriptRoot
New-Item -ItemType Directory -Force bin | Out-Null
$sourceFiles = @(Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
javac -encoding UTF-8 -d bin $sourceFiles
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
java -cp bin library.LibraryApp
