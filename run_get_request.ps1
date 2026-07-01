# Simple GET Request Test Runner - Optimized
# This script builds classpath with essential JARs only

$separator = "=" * 80

Write-Host "`n$separator" -ForegroundColor Cyan
Write-Host "BUILDING CLASSPATH (ESSENTIAL JARS ONLY)..." -ForegroundColor Green
Write-Host "$separator`n" -ForegroundColor Cyan

# Initialize classpath
$classpath = @()
$classpath += ".\target\test-classes"
$classpath += ".\target\classes"

# Add essential JARs only
$m2repo = "$env:USERPROFILE\.m2\repository"
if (Test-Path $m2repo) {
    # Essential dependencies for REST-ASSURED
    $patterns = @(
        "rest-assured*",
        "json-path*",
        "hamcrest*",
        "groovy*",
        "httpclient*",
        "httpcore*",
        "commons-*"
    )

    foreach ($pattern in $patterns) {
        $jars = Get-ChildItem $m2repo -Include "$pattern.jar" -Recurse -ErrorAction SilentlyContinue | Select-Object -ExpandProperty FullName
        if ($jars) {
            $classpath += $jars
        }
    }

    Write-Host "OK Built classpath with $(($classpath | Measure-Object).Count) entries" -ForegroundColor Green
} else {
    Write-Host "WARNING Maven repository not found at $m2repo" -ForegroundColor Yellow
}

$cpContent = $classpath -join ";"

Write-Host "`n$separator" -ForegroundColor Cyan
Write-Host "COMPILING SimpleGetTest.java..." -ForegroundColor Green
Write-Host "$separator`n" -ForegroundColor Cyan

# Compile
javac -cp $cpContent src/test/java/tests/api/SimpleGetTest.java -d target/test-classes 2>&1 | ForEach-Object { Write-Host $_ }

Write-Host "`n$separator" -ForegroundColor Cyan
Write-Host "RUNNING GET REQUEST TEST..." -ForegroundColor Green
Write-Host "$separator`n" -ForegroundColor Cyan

# Run
java -cp $cpContent tests.api.SimpleGetTest

Write-Host "`n$separator" -ForegroundColor Cyan
Write-Host "TEST EXECUTION COMPLETE" -ForegroundColor Green
Write-Host "$separator`n" -ForegroundColor Cyan

