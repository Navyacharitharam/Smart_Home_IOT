#!/bin/bash

set -e

echo "=================================="
echo "Running Smart Home IoT Hub Tests"
echo "=================================="

# Color codes
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

FAILED=0

# Java tests
echo -e "\n${YELLOW}[1/7] Running Java Aggregator Tests...${NC}"
cd /app/services/java-aggregator
if mvn test; then
    echo -e "${GREEN}✓ Java tests passed${NC}"
else
    echo -e "${RED}✗ Java tests failed${NC}"
    FAILED=$((FAILED + 1))
fi

# Python tests
echo -e "\n${YELLOW}[2/7] Running Python ML Tests...${NC}"
cd /app/services/python-ml
if python3 -m pytest test_anomaly_detector.py -v; then
    echo -e "${GREEN}✓ Python tests passed${NC}"
else
    echo -e "${RED}✗ Python tests failed${NC}"
    FAILED=$((FAILED + 1))
fi

# Node.js tests
echo -e "\n${YELLOW}[3/7] Running Node.js Stream Tests...${NC}"
cd /app/services/nodejs-stream
if npm test; then
    echo -e "${GREEN}✓ Node.js tests passed${NC}"
else
    echo -e "${RED}✗ Node.js tests failed${NC}"
    FAILED=$((FAILED + 1))
fi

# Kotlin tests
echo -e "\n${YELLOW}[4/7] Running Kotlin Rules Engine Tests...${NC}"
cd /app/services/kotlin-rules
if ./gradlew test; then
    echo -e "${GREEN}✓ Kotlin tests passed${NC}"
else
    echo -e "${RED}✗ Kotlin tests failed${NC}"
    FAILED=$((FAILED + 1))
fi

# C++ tests
echo -e "\n${YELLOW}[5/7] Running C++ Parser Tests...${NC}"
cd /app/services/cpp-parser/build
if ctest --output-on-failure; then
    echo -e "${GREEN}✓ C++ tests passed${NC}"
else
    echo -e "${RED}✗ C++ tests failed${NC}"
    FAILED=$((FAILED + 1))
fi

# Swift tests
echo -e "\n${YELLOW}[6/7] Running Swift Notification Tests...${NC}"
cd /app/services/swift-notifications
if swift test; then
    echo -e "${GREEN}✓ Swift tests passed${NC}"
else
    echo -e "${RED}✗ Swift tests failed${NC}"
    FAILED=$((FAILED + 1))
fi

# Go tests
echo -e "\n${YELLOW}[7/7] Running Go Gateway Tests...${NC}"
cd /app/services/go-gateway
if go test -v; then
    echo -e "${GREEN}✓ Go tests passed${NC}"
else
    echo -e "${RED}✗ Go tests failed${NC}"
    FAILED=$((FAILED + 1))
fi

# Summary
echo -e "\n=================================="
echo -e "Test Summary"
echo -e "=================================="

if [ $FAILED -eq 0 ]; then
    echo -e "${GREEN}✓ All 7 services passed tests!${NC}"
    echo -e "${GREEN}✓ Smart Home IoT Hub is ready!${NC}"
    exit 0
else
    echo -e "${RED}✗ $FAILED service(s) failed tests${NC}"
    exit 1
fi