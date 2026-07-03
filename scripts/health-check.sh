#!/bin/bash
echo "Checking system health..."
echo ""

# Check Docker
echo "Docker:"
docker ps --format "table {{.Names}}\t{{.Status}}\t{{.Ports}}" 2>/dev/null || echo "  Docker not running"

# Check backend
echo ""
echo "Backend:"
curl -s -o /dev/null -w "  HTTP %{http_code}" http://localhost:8080/api/management/health 2>/dev/null && echo " - Backend OK" || echo "  Backend not reachable"

# Check AI service
echo "AI Service:"
curl -s -o /dev/null -w "  HTTP %{http_code}" http://localhost:8000/api/v1/health 2>/dev/null && echo " - AI Service OK" || echo "  AI Service not reachable"

# Check frontend
echo "Frontend:"
curl -s -o /dev/null -w "  HTTP %{http_code}" http://localhost:80 2>/dev/null && echo " - Frontend OK" || echo "  Frontend not reachable"

echo ""
echo "Health check complete."
