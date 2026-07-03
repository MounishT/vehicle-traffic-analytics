#!/bin/bash
# Setup script for Vehicle Traffic Analytics Platform

echo "Setting up Vehicle Traffic Analytics Platform..."

# Check prerequisites
command -v docker >/dev/null 2>&1 || { echo "Docker is required but not installed."; exit 1; }
command -v java >/dev/null 2>&1 || echo "Warning: Java 21 not found (needed for local backend dev)"
command -v node >/dev/null 2>&1 || echo "Warning: Node.js not found (needed for local frontend dev)"
command -v python3 >/dev/null 2>&1 || echo "Warning: Python 3 not found (needed for local AI service dev)"

# Docker setup
echo "Starting Docker services..."
docker-compose -f docker/docker-compose.yml up -d
echo "Services started. Access the application at http://localhost"
echo ""
echo "Default credentials: admin / admin123"
