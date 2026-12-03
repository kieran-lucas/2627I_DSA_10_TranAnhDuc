param(
    [ValidateRange(1, 5)]
    [int]$Forks = 3,
    [string]$OutputDirectory = $PSScriptRoot
)

$ErrorActionPreference = 'Stop'
$OutputDirectory = $ExecutionContext.SessionState.Path.GetUnresolvedProviderPathFromPSPath($OutputDirectory)
$week04 = (Get-Item -LiteralPath (Join-Path $PSScriptRoot '../../Week 04')).FullName
$jar = (Get-Item -LiteralPath (Join-Path $PSScriptRoot '../../../lib/algs4.jar')).FullName
$tempRoot = (Get-Item -LiteralPath ([System.IO.Path]::GetTempPath())).FullName
$stage = Join-Path $tempRoot ('dsa-cutoff-' + [Guid]::NewGuid().ToString('N'))
New-Item -ItemType Directory -Path $stage | Out-Null

Push-Location -LiteralPath $week04
try {
    $compilerArgs = @(
        '-encoding', 'UTF-8', '-cp', $jar, '-d', $stage,
        (Join-Path $week04 'BenchmarkData.java'),
        (Join-Path $PSScriptRoot 'MergeCutoff.java'),
        (Join-Path $PSScriptRoot 'CutoffBenchmark.java')
    )
    & javac @compilerArgs
    if ($LASTEXITCODE -ne 0) { throw 'Compilation failed.' }

    $data = Join-Path $stage 'data.zip'
    $csv = Join-Path $stage 'measurements.csv'
    $classpath = $stage + [System.IO.Path]::PathSeparator + $jar
    $javaArgs = @('-Xms256m', '-Xmx256m', '-cp', $classpath, 'CutoffBenchmark')
    & java @javaArgs prepare $data $Forks
    if ($LASTEXITCODE -ne 0) { throw 'Dataset creation failed.' }

    $encoding = [System.Text.UTF8Encoding]::new($false)
    for ($fork = 1; $fork -le $Forks; $fork++) {
        Write-Host "Measuring JVM $fork of $Forks"
        $rows = & java @javaArgs measure $data $fork
        if ($LASTEXITCODE -ne 0) { throw "Measurement failed in JVM $fork." }
        if ($fork -eq 1) {
            [System.IO.File]::WriteAllLines($csv, [string[]]$rows, $encoding)
        } else {
            [System.IO.File]::AppendAllLines($csv, [string[]]($rows | Select-Object -Skip 1), $encoding)
        }
    }

    if (-not (Test-Path -LiteralPath $OutputDirectory -PathType Container)) {
        New-Item -ItemType Directory -Path $OutputDirectory | Out-Null
    }
    Copy-Item -LiteralPath $data, $csv -Destination $OutputDirectory
} finally {
    Pop-Location
    $resolved = (Get-Item -LiteralPath $stage).FullName
    if ($resolved -eq $stage -and (Split-Path -Parent $resolved) -eq $tempRoot) {
        Remove-Item -LiteralPath $resolved -Recurse -Force
    }
}
