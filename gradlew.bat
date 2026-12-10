@echo off
cd /d "%~dp0"
rem Windows wrapper will fail without gradlew.bat; use JDK-installed gradle if present, else this is CI-only.
rem Gradle must be installed manually on Windows. For CI use GitHub Actions gradle/gradle-build-action.
echo "Windows users: install gradle manually or run from Linux/macOS CI."
rem fallback: nothing