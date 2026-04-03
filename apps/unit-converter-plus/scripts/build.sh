#!/bin/bash
#
# Build script for Unit Converter Plus
# Usage: ./scripts/build.sh [debug|release|staging|all]
#

set -e

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Default build type
BUILD_TYPE="${1:-debug}"
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_DIR="$(dirname "$SCRIPT_DIR")"

echo -e "${GREEN}=== Unit Converter Plus Build ===${NC}"
echo "Build type: $BUILD_TYPE"
echo "Project dir: $PROJECT_DIR"
echo ""

# Navigate to project directory
cd "$PROJECT_DIR"

# Check for gradlew
if [ ! -f "./gradlew" ]; then
    echo -e "${RED}Error: gradlew not found in $PROJECT_DIR${NC}"
    echo "Make sure you're running this from the project root."
    exit 1
fi

# Make gradlew executable
chmod +x ./gradlew

# Function to build debug
build_debug() {
    echo -e "${YELLOW}Building Debug APK...${NC}"
    ./gradlew clean assembleDebug
    echo -e "${GREEN}✓ Debug build complete${NC}"
    echo "Output: app/build/outputs/apk/debug/"
    ls -la app/build/outputs/apk/debug/*.apk 2>/dev/null || true
}

# Function to build release
build_release() {
    echo -e "${YELLOW}Building Release APK...${NC}"
    
    # Check for signing config
    if [ ! -f "signing/release.keystore" ]; then
        echo -e "${YELLOW}Warning: Release keystore not found at signing/release.keystore${NC}"
        echo -e "${YELLOW}Building unsigned release APK...${NC}"
    fi
    
    ./gradlew clean assembleRelease
    echo -e "${GREEN}✓ Release build complete${NC}"
    echo "Output: app/build/outputs/apk/release/"
    ls -la app/build/outputs/apk/release/*.apk 2>/dev/null || true
}

# Function to build staging
build_staging() {
    echo -e "${YELLOW}Building Staging APK...${NC}"
    ./gradlew clean assembleStaging
    echo -e "${GREEN}✓ Staging build complete${NC}"
    echo "Output: app/build/outputs/apk/staging/"
    ls -la app/build/outputs/apk/staging/*.apk 2>/dev/null || true
}

# Function to build release bundle (AAB)
build_bundle() {
    echo -e "${YELLOW}Building Release Bundle (AAB)...${NC}"
    ./gradlew clean bundleRelease
    echo -e "${GREEN}✓ Release bundle complete${NC}"
    echo "Output: app/build/outputs/bundle/release/"
    ls -la app/build/outputs/bundle/release/*.aab 2>/dev/null || true
}

# Main build logic
case "$BUILD_TYPE" in
    debug)
        build_debug
        ;;
    release)
        build_release
        build_bundle
        ;;
    staging)
        build_staging
        ;;
    all)
        build_debug
        build_staging
        build_release
        build_bundle
        ;;
    *)
        echo -e "${RED}Unknown build type: $BUILD_TYPE${NC}"
        echo "Usage: ./scripts/build.sh [debug|release|staging|all]"
        exit 1
        ;;
esac

echo ""
echo -e "${GREEN}=== Build completed successfully ===${NC}"
