# WINDOWS_RUN.ps1
Clear-Host
Write-Host "[*] Compiling..."

# Remove old compile error file if it exists
Remove-Item -Path "compileErrors.txt" -ErrorAction SilentlyContinue

# Attempt to compile and capture errors
$compileErrors = & javac -d bin src\*.java 2>&1

if ($LASTEXITCODE -eq 0) {
    Write-Host "[+] Compilation Successful!"
    Write-Host "[*] Running Program..."
    Write-Host "------------------------------"
    java -cp bin TextEncryptor
} else {
    Write-Host "[-] Compilation Failed! Check errors below:"
    Write-Host "-------------------------------------------"
    $compileErrors | Out-File compileErrors.txt
    Get-Content compileErrors.txt
}

