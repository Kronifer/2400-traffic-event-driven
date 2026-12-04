param(
    [Parameter(Mandatory)]
    [string]$CarFilePath
)

java -classpath ../src Main $CarFilePath ../inputs/intersections_identical_equal.txt
Start-Sleep 1
java -classpath ../src Main $CarFilePath ../inputs/intersections_identical.txt
Start-Sleep 1
java -classpath ../src Main $CarFilePath ../inputs/intersections_random_1.txt
Start-Sleep 1
java -classpath ../src Main $CarFilePath ../inputs/intersections_random_2.txt