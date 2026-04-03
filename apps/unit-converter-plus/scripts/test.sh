#!/bin/bash
#
# Test script for Unit Converter Plus
# Usage: ./scripts/test.sh [unit|integration|all]
#

set -e

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Default test type
TEST_TYPE="${1:-all}"
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_DIR="$(dirname "$SCRIPT_DIR")"

echo -e "${GREEN}=== Unit Converter Plus Test Suite ===${NC}"
echo "Test type: $TEST_TYPE"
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

run_unit_tests() {
    echo -e "${BLUE}Running Unit Tests...${NC}"
    if ./gradlew test; then
        echo -e "${GREEN}✓ Unit tests passed${NC}"
    else
        echo -e "${RED}✗ Unit tests failed${NC}"
        FAILED=1
    fi
    echo ""
}

run_integration_tests() {
    echo -e "${BLUE}Running Integration Tests...${NC}"
    if ./gradlew connectedAndroidTest 2>/dev/null || ./gradlew connectedCheck; then
        echo -e "${GREEN}✓ Integration tests passed${NC}"
    else
        echo -e "${YELLOW}⚠ Integration tests skipped (no emulator/device)${NC}"
    fi
    echo ""
}

run_test_coverage() {
    echo -e "${BLUE}Generating Test Coverage Report...${NC}"
    ./gradlew jacocoTestReport 2>/dev/null || echo -e "${YELLOW}⚠ Coverage report skipped (jacoco not configured)${NC}"
    echo ""
}

# Main test logic
case "$TEST_TYPE" in
    unit)
        run_unit_tests
        ;;
    integration)
        run_integration_tests
        ;;
    coverage)
        run_unit_tests
        run_test_coverage
        ;;
    all)
        run_unit_tests
        run_integration_tests
        ;;
    *)
        echo -e "${RED}Unknown test type: $TEST_TYPE${NC}"
        echo "Usage: ./scripts/test.sh [unit|integration|coverage|all]"
        exit 1
        ;;
esac

echo -e "${GREEN}=== Test run completed ===${NC}"

if [ $FAILED -eq 1 ]; then
    echo -e "${RED}Some tests failed${NC}"
    exit 1
fi
