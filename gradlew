#!/bin/bash
set -e
cd "$(dirname "$0")"

GRADLE_VERSION="8.7"
GRADLE_USER_HOME="${GRADLE_USER_HOME:-$HOME/.gradle}"
WRAPPER_DIST="$GRADLE_USER_HOME/wrapper/dists/gradle-$GRADLE_VERSION-bin"
ZIP_PATH="$WRAPPER_DIST/gradle-$GRADLE_VERSION-bin.zip"
TAR_PATH="$WRAPPER_DIST/gradle-$GRADLE_VERSION-bin.tar"
UNZIP_DIR="$WRAPPER_DIST/gradle-$GRADLE_VERSION"

mkdir -p "$WRAPPER_DIST"

# Try to use existing Gradle if in PATH
if command -v gradle >/dev/null 2>&1; then
    echo "Using Gradle from PATH"
    exec gradle "$@"
fi

# Download Gradle if not present
if [ ! -x "$UNZIP_DIR/bin/gradle" ]; then
    echo "Downloading Gradle $GRADLE_VERSION..."
    curl -fsSL "https://services.gradle.org/distributions/gradle-$GRADLE_VERSION-bin.tar" -o "$TAR_PATH"
    tar -xf "$TAR_PATH" -C "$WRAPPER_DIST" --strip-components=1
    rm -f "$TAR_PATH"
fi

export PATH="$UNZIP_DIR/bin:$PATH"
exec gradle "$@"