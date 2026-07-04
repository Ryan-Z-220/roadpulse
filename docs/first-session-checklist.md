# First Session Checklist

Use this checklist for the first local RoadPulse run. Record any failures in `development-log.md` rather than silently working around them.

## 1. Create the repository

```powershell
git init
git add .
git commit -m "chore: initialise RoadPulse v0.1"
```

Create an empty GitHub repository, then add its remote and push the `main` branch.

## 2. Check prerequisites

```powershell
java -version
node -v
npm -v
docker --version
docker compose version
```

Recommended baseline:

- Java 21
- Node.js 22 or newer
- Docker Desktop with Compose

## 3. Start the stack

```powershell
Copy-Item .env.example .env
docker compose up --build
```

Wait for PostgreSQL and Spring Boot to finish starting. Then open `http://localhost:3000`.

## 4. Verify the health endpoint

```powershell
Invoke-RestMethod http://localhost:8080/actuator/health
```

Expected status: `UP`.

## 5. Submit a reading

Either click **Send demo reading** in the dashboard or run:

```powershell
./scripts/send-demo-reading.ps1
```

## 6. Verify persistence

Refresh the dashboard and confirm that the reading remains after refreshing the browser. Restart only the frontend and backend containers and confirm that the PostgreSQL volume still retains the data.

## 7. Verify tests

```powershell
cd frontend
npm install
npm test
npm run build
cd ../backend
mvn test
```

The Docker build can compile the backend even when Maven is not installed locally, but installing Maven is useful for faster development.

## 8. Push and inspect GitHub Actions

After pushing, open the repository's **Actions** tab. Confirm that the backend and frontend jobs both pass.

## 9. Write the first real development-log entry

Record:

- What worked immediately
- Any version or networking errors
- The root cause
- The final fix
- What Docker, CI, and integration mean in your own words after seeing them operate
