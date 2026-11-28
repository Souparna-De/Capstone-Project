@echo off
javac *.java
java Main < sample.txt > tests\sample.actual
fc.exe tests\sample.actual expected.txt > nul && (echo PASS sample) || (echo FAIL sample)
for %%f in (tests\*.in) do (
    java Main < "%%f" > "%%~dpnf.actual"
    fc.exe "%%~dpnf.actual" "%%~dpnf.out" > nul && (echo PASS %%~nf) || (echo FAIL %%~nf)
)