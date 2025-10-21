# PowerShell script to start all services

Write-Host "================================================" -ForegroundColor Cyan
Write-Host "Conference Manager System - Starting All Services" -ForegroundColor Cyan
Write-Host "================================================" -ForegroundColor Cyan
Write-Host ""

# Check if Java is installed
Write-Host "Checking Java installation..." -ForegroundColor Yellow
try {
    $javaVersion = java -version 2>&1 | Select-String "version"
    Write-Host "✓ Java found: $javaVersion" -ForegroundColor Green
} catch {
    Write-Host "✗ Java not found. Please install Java 17 or higher." -ForegroundColor Red
    exit 1
}

# Check if Node.js is installed
Write-Host "Checking Node.js installation..." -ForegroundColor Yellow
try {
    $nodeVersion = node --version
    Write-Host "✓ Node.js found: $nodeVersion" -ForegroundColor Green
} catch {
    Write-Host "✗ Node.js not found. Please install Node.js 18 or higher." -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "Starting services..." -ForegroundColor Cyan
Write-Host ""

# Start Auth Service
Write-Host "1. Starting Auth Service (Port 8081)..." -ForegroundColor Yellow
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd 'backend\auth-service'; Write-Host 'Auth Service Starting...' -ForegroundColor Green; .\mvnw.cmd spring-boot:run"

# Wait a bit before starting the next service
Start-Sleep -Seconds 3

# Start Conference Service
Write-Host "2. Starting Conference Service (Port 8082)..." -ForegroundColor Yellow
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd 'backend\conference-service'; Write-Host 'Conference Service Starting...' -ForegroundColor Green; .\mvnw.cmd spring-boot:run"

# Wait a bit before starting the frontend
Start-Sleep -Seconds 3

# Start Frontend
Write-Host "3. Starting Frontend (Port 5173)..." -ForegroundColor Yellow
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd 'frontend'; Write-Host 'Frontend Starting...' -ForegroundColor Green; npm run dev"

Write-Host ""
Write-Host "================================================" -ForegroundColor Cyan
Write-Host "All services are starting!" -ForegroundColor Green
Write-Host "================================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Please wait for all services to fully start..." -ForegroundColor Yellow
Write-Host ""
Write-Host "Access the application at:" -ForegroundColor Cyan
Write-Host "  Frontend:               http://localhost:5173" -ForegroundColor White
Write-Host "  Auth Service Swagger:   http://localhost:8081/swagger-ui.html" -ForegroundColor White
Write-Host "  Conference Swagger:     http://localhost:8082/swagger-ui.html" -ForegroundColor White
Write-Host ""
Write-Host "Demo Credentials:" -ForegroundColor Cyan
Write-Host "  Admin:     admin / admin123" -ForegroundColor White
Write-Host "  Organizer: organizer / organizer123" -ForegroundColor White
Write-Host "  Reviewer:  reviewer / reviewer123" -ForegroundColor White
Write-Host "  Author:    author / author123" -ForegroundColor White
Write-Host "  User:      user / user123" -ForegroundColor White
Write-Host ""
Write-Host "Press Ctrl+C to stop this script (services will continue running)" -ForegroundColor Yellow
Write-Host "To stop all services, close the individual PowerShell windows" -ForegroundColor Yellow
Write-Host ""

# Keep the script running
while ($true) {
    Start-Sleep -Seconds 1
}
