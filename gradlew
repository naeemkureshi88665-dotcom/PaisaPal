#!/bin/bash
set -e
cd "$(dirname "$0")"

GRADLE_VERSION="8.7"
GRADLE_USER_HOME="${GRADLE_USER_HOME:-$HOME/.gradle}"
WRAPPER_DIST="$GRADLE_USER_HOME/wrapper/dists/gradle-$GRADLE_VERSION-bin"
ZIP_PATH="$WRAPPER_DIST/gradle-$GRADLE_VERSION-bin.zip"
UNZIP_DIR="$WRAPPER_DIST/gradle-$GRADLE_VERSION"

mkdir -p "$WRAPPER_DIST"

if [ ! -x "$UNZIP_DIR/bin/gradle" ]; then
    echo "Downloading Gradle $GRADLE_VERSION..."
    if [ ! -f "$ZIP_PATH" ]; then
        curl -fsSL "https://services.gradle.org/distributions/gradle-$GRADLE_VERSION-bin.zip" -o "$ZIP_PATH"
    fi
    # jar xf works without unzip (available with JDK)
    (cd "$WRAPPER_DIST" && jar xf "$ZIP_PATH")
    rm -rf "$WRAPPER_DIST/gradle-$GRADLE_VERSION"
    rm -f "$ZIP_PATH" || true
fi

export PATH="$UNZIP_DIR/bin:$PATH"
gradle "$@"