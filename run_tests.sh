#!/bin/bash

# OpenEMR Automation Test Execution Script
# This script provides convenient ways to run different test suites

set -e  # Exit on any error

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Function to print colored output
print_color() {
    printf "${!1}%s${NC}\n" "$2"
}

# Function to run Maven command with error handling
run_maven() {
    print_color "BLUE" "Executing: mvn $*"
    if mvn "$@"; then
        print_color "GREEN" "✅ Command completed successfully"
    else
        print_color "RED" "❌ Command failed with exit code $?"
        exit 1
    fi
}

# Function to open reports
open_reports() {
    if [[ -f "target/site/serenity/index.html" ]]; then
        print_color "GREEN" "📊 Opening Serenity reports..."
        if command -v open >/dev/null 2>&1; then
            open target/site/serenity/index.html
        elif command -v xdg-open >/dev/null 2>&1; then
            xdg-open target/site/serenity/index.html
        else
            print_color "YELLOW" "Please open target/site/serenity/index.html in your browser"
        fi
    else
        print_color "YELLOW" "⚠️  No reports found. Run tests first."
    fi
}

# Display usage information
usage() {
    echo "OpenEMR Automation Test Runner"
    echo ""
    echo "Usage: $0 [OPTION]"
    echo ""
    echo "Options:"
    echo "  all         Run all test scenarios"
    echo "  smoke       Run smoke test scenarios only"
    echo "  login       Run login test scenarios only"
    echo "  dashboard   Run dashboard test scenarios only"
    echo "  negative    Run negative test scenarios only"
    echo "  compile     Compile the project"
    echo "  clean       Clean and compile the project"
    echo "  report      Generate and open Serenity reports"
    echo "  firefox     Run tests with Firefox browser"
    echo "  edge        Run tests with Edge browser"
    echo "  headless    Run tests in headless Chrome mode"
    echo "  help        Show this help message"
    echo ""
    echo "Examples:"
    echo "  $0 smoke                    # Run smoke tests"
    echo "  $0 login                    # Run login tests"
    echo "  $0 firefox                  # Run all tests with Firefox"
    echo ""
}

# Main execution logic
case "${1:-help}" in
    "all")
        print_color "BLUE" "🚀 Running all test scenarios..."
        run_maven clean test
        run_maven serenity:aggregate
        open_reports
        ;;
    "smoke")
        print_color "BLUE" "🚀 Running smoke test scenarios..."
        run_maven clean test -Dcucumber.filter.tags="@smoke"
        run_maven serenity:aggregate
        open_reports
        ;;
    "login")
        print_color "BLUE" "🚀 Running login test scenarios..."
        run_maven clean test -Dcucumber.filter.tags="@login"
        run_maven serenity:aggregate
        open_reports
        ;;
    "dashboard")
        print_color "BLUE" "🚀 Running dashboard test scenarios..."
        run_maven clean test -Dcucumber.filter.tags="@dashboard"
        run_maven serenity:aggregate
        open_reports
        ;;
    "negative")
        print_color "BLUE" "🚀 Running negative test scenarios..."
        run_maven clean test -Dcucumber.filter.tags="@negative"
        run_maven serenity:aggregate
        open_reports
        ;;
    "firefox")
        print_color "BLUE" "🚀 Running tests with Firefox browser..."
        run_maven clean test -Dwebdriver.driver=firefox
        run_maven serenity:aggregate
        open_reports
        ;;
    "edge")
        print_color "BLUE" "🚀 Running tests with Edge browser..."
        run_maven clean test -Dwebdriver.driver=edge
        run_maven serenity:aggregate
        open_reports
        ;;
    "headless")
        print_color "BLUE" "🚀 Running tests in headless mode..."
        print_color "YELLOW" "⚠️  Make sure to uncomment headless options in WebDriverUtils.java"
        run_maven clean test
        run_maven serenity:aggregate
        open_reports
        ;;
    "compile")
        print_color "BLUE" "🔨 Compiling project..."
        run_maven compile test-compile
        ;;
    "clean")
        print_color "BLUE" "🧹 Cleaning and compiling project..."
        run_maven clean compile test-compile
        ;;
    "report")
        print_color "BLUE" "📊 Generating Serenity reports..."
        run_maven serenity:aggregate
        open_reports
        ;;
    "help"|*)
        usage
        ;;
esac
