# Average API

A Java 17 Spring Boot API that calculates the average of two or three numbers.

## Run locally

```shell
mvn spring-boot:run
```

Send a request:

```shell
curl -X POST http://localhost:8080/api/average \
  -H "Content-Type: application/json" \
  -d "{\"numbers\":[3,2,4]}"
```

The response is:

```json
{"average":3}
```

The `numbers` array must contain exactly two or three numbers. Invalid requests
receive HTTP 400.

## Docker

```shell
docker build -t average-api .
docker run --rm -p 8080:8080 average-api
```

## GitHub Actions and Docker Hub

The workflow in `.github/workflows/maven.yml` runs the Maven tests on pushes
and pull requests to `main`. After tests pass on a push to `main`, it builds
and publishes `average-api:latest` and a commit-SHA tag to Docker Hub.

Add these repository secrets in GitHub under **Settings → Secrets and variables
→ Actions**:

- `DOCKERHUB_USERNAME`: your Docker Hub username
- `DOCKERHUB_TOKEN`: a Docker Hub access token
