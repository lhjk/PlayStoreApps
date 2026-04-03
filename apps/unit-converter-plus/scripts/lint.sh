#!/bin/bash
#
# Lint script for Unit Converter Plus
# Runs ktlint and detekt for code quality checks
# Usage: ./scripts/lint.sh [ktlint|detekt|all|fix]
#

set -e

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Default lint type
LINT_TYPE="${1:-all}"
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_DIR="$(dirname "$SCRIPT_DIR")"

echo -e "${GREEN}=== Unit Converter Plus Lint Checks ===${NC}"
echo "Lint type: $LINT_TYPE"
echo ""

# Navigate to project directory
cd "$PROJECT_DIR"

# Check for gradlew
if [ ! -f "./gradlew" ]; then
    echo -e "${RED}Error: gradlew not found${NC}"
    exit 1
fi

chmod +x ./gradlew

# Track results
FAILED=0

run_ktlint() {
    echo -e "${BLUE}Running KtLint...${NC}"
    
    # Check if ktlint plugin is available
    if ./gradlew tasks --all | grep -q "ktlint"; then
        if ./gradlew ktlintCheck; then
            echo -e "${GREEN}✓ KtLint passed${NC}"
        else
            echo -e "${RED}✗ KtLint found issues${NC}"
            echo "Run './scripts/lint.sh fix' to auto-fix issues"
            FAILED=1
        fi
    else
        echo -e "${YELLOW}⚠ KtLint plugin not configured${NC}"
        echo "Add org.jlleitschuh.gradle.ktlint to your build.gradle.kts"
    fi
    echo ""
}

run_detekt() {
    echo -e "${BLUE}Running Detekt...${NC}"
    
    # Check if detekt plugin is available
    if ./gradlew tasks --all | grep -q "detekt"; then
        if ./gradlew detekt; then
            echo -e "${GREEN}✓ Detekt passed${NC}"
        else
            echo -e "${RED}✗ Detekt found issues${NC}"
            FAILED=1
        fi
    else
        echo -e "${YELLOW}⚠ Detekt plugin not configured${NC}"
        echo "Add io.gitlab.arturbosch.detekt to your build.gradle.kts"
    fi
    echo ""
}

run_android_lint() {
    echo -e "${BLUE}Running Android Lint...${NC}"
    if ./gradlew lint; then
        echo -e "${GREEN}✓ Android Lint passed${NC}"
    else
        echo -e "${RED}✗ Android Lint found issues${NC}"
        FAILED=1
    fi
    echo ""
}

fix_ktlint() {
    echo -e "${YELLOW}Auto-fixing KtLint issues...${NC}"
    
    if ./gradlew tasks --all | grep -q "ktlint"; then
        ./gradlew ktlintFormat
        echo -e "${GREEN}✓ KtLint auto-fix complete${NC}"
    else
        echo -e "${YELLOW}⚠ KtLint plugin not configured${NC}"
    fi
    echo ""
}

# Main lint logic
case "$LINT_TYPE" in
    ktlint)
        run_ktlint
        ;;
    detekt)
        run_detekt
        ;;
    android)
        run_android_lint
        ;;
    fix)
        fix_ktlint
        ;;
    all)
        run_ktlint
        run_detekt
        run_android_lint
        ;;
    *)
        echo -e "${RED}Unknown lint type: $LINT_TYPE${NC}"
        echo "Usage: ./scripts/lint.sh [ktlint|detekt|android|all|fix]"
        exit 1
        ;;
esac

echo -e "${GREEN}=== Lint checks completed ===${NC}"

if [ $FAILED -eq 1 ]; then
    echo -e "${RED}Some lint checks failed${NC}"
    exit 1
fi
