# 2.0
# 修复 mvnw.cmd 在 Windows CMD 下的 CRLF 问题
$files = @("mvnw.cmd", "mvnw")
foreach ($f in $files) {
    if (Test-Path $f) {
        $content = Get-Content -Raw $f
        $content = $content -replace "`r`n", "`n" -replace "`n", "`r`n"
        [IO.File]::WriteAllText((Join-Path (Get-Location) $f), $content)
        Write-Host "Fixed CRLF: $f"
    }
}
