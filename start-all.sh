#!/bin/bash

echo "================================================"
echo "Conference Manager System - Starting All Services"
echo "================================================"
echo ""

# Check if Java is installed
echo "Checking Java installation..."
if command -v java &> /dev/null; then
    echo "✓ Java found: $(java -version 2>&1 | head -n 1)"
else
    echo "✗ Java not found. Please install Java 17 or higher."
    exit 1
fi

# Check if Node.js is installed
echo "Checking Node.js installation..."
if command -v node &> /dev/null; then
    echo "✓ Node.js found: $(node --version)"
else
    echo "✗ Node.js not found. Please install Node.js 18 or higher."
    exit 1
fi

echo ""
echo "Starting services..."
echo ""

# Start Auth Service
echo "1. Starting Auth Service (Port 8081)..."
cd backend/auth-service
./mvnw spring-boot:run > ../../logs/auth-service.log 2>&1 &
AUTH_PID=$!
cd ../..

# Wait a bit
sleep 3

# Start Conference Service
echo "2. Starting Conference Service (Port 8082)..."
cd backend/conference-service
./mvnw spring-boot:run > ../../logs/conference-service.log 2>&1 &
CONF_PID=$!
cd ../..

# Wait a bit
sleep 3

# Start Frontend
echo "3. Starting Frontend (Port 5173)..."
cd frontend
npm run dev > ../logs/frontend.log 2>&1 &
FRONT_PID=$!
cd ..

echo ""
echo "================================================"
echo "All services are starting!"
echo "================================================"
echo ""
echo "Process IDs:"
echo "  Auth Service:       $AUTH_PID"
echo "  Conference Service: $CONF_PID"
echo "  Frontend:           $FRONT_PID"
echo ""
echo "Logs are being written to the 'logs' directory"
echo ""
echo "Access the application at:"
echo "  Frontend:               http://localhost:5173"
echo "  Auth Service Swagger:   http://localhost:8081/swagger-ui.html"
echo "  Conference Swagger:     http://localhost:8082/swagger-ui.html"
echo ""
echo "Demo Credentials:"
echo "  Admin:     admin / admin123"
echo "  Organizer: organizer / organizer123"
echo "  Reviewer:  reviewer / reviewer123"
echo "  Author:    author / author123"
echo "  User:      user / user123"
echo ""
echo "To stop all services, press Ctrl+C"
echo ""

# Function to kill all processes on exit
cleanup() {
    echo ""
    echo "Stopping all services..."
    kill $AUTH_PID $CONF_PID $FRONT_PID 2>/dev/null
    echo "All services stopped."
    exit 0
}

# Trap Ctrl+C and call cleanup
trap cleanup INT

# Keep script running
while true; do
    sleep 1
done
