#!/bin/bash

clear
echo "[*] Compiling..."

# Compile and capture errors
javac -d bin src/*.java 2> compileErrors.txt
if [ $? -eq 0 ]; then
    echo "[+] Compilation Successful!"
    echo "[*] Running Program..."
    echo "------------------------------"
    java -cp bin TextEncryptor
    rm -f compileErrors.txt  # only delete if compilation was successful
else
    echo "[-] Compilation Failed! Check errors below:"
    echo "-------------------------------------------"
    cat compileErrors.txt
fi
