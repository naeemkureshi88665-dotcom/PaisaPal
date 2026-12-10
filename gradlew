#!/bin/bash
set -e
cd "$(dirname "$0")"

GRADLE_VERSION="8.7"
GRADLE_USER_HOME="${GRADLE_USER_HOME:-$HOME/.gradle}"
WRAPPER_DIST="$GRADLE_USER_HOME/wrapper/dists/gradle-$GRADLE_VERSION-bin"
ZIP_PATH="$WRAPPER_DIST/gradle-$GRADLE_VERSION-bin.zip"
UNZIP_DIR="$WRAPPER_DIST/gradle-$GRADLE_VERSION"

mkdir -p "$WRAPPER_DIST"

if command -v gradle >/dev/null 2>&1; then
    echo "Using Gradle from PATH: $(gradle --version 2>&1 | head -1)"
    exec gradle "$@"
fi

if [ ! -x "$UNZIP_DIR/bin/gradle" ]; then
    echo "Downloading Gradle $GRADLE_VERSION..."
    curl -fsSL "https://services.gradle.org/distributions/gradle-$GRADLE_VERSION-bin.zip" -o "$ZIP_PATH"
    python3 -c "import zipfile; zipfile.ZipFile('$ZIP_PATH').extractall('$WRAPPER_DIST')"
    rm -f "$ZIP_PATH"
fi

export PATH="$UNZIP_DIR/bin:$PATH"
exec gradle "$@"
"