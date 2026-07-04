$body = @{
    deviceId = "powershell-demo"
    journeyId = "auckland-demo-journey"
    recordedAt = (Get-Date).ToUniversalTime().ToString("o")
    latitude = -36.8485
    longitude = 174.7633
    verticalAccelerationMps2 = 8.7
    speedKph = 42.0
} | ConvertTo-Json

Invoke-RestMethod `
    -Method Post `
    -Uri "http://localhost:8080/api/v1/readings" `
    -ContentType "application/json" `
    -Body $body
