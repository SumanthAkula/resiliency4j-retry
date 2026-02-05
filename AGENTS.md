# AGENTS.md

This file contains guidelines and commands for agentic coding agents working in this resilience-retry repository.

## Project Overview

This is a multi-module Spring Boot project demonstrating resilience and retry patterns with two main modules:
- **root module**: `resilience-retry` - A client application that demonstrates retry patterns
- **api-server**: A mock API server that simulates unreliable responses

Both modules use Java 17, Spring Boot 4.0.2, and JUnit 5 for testing.

## Build and Run Commands

### Root Module (resilience-retry)
```bash
# Build the project
./gradlew build

# Run the application
./gradlew bootRun

# Clean and build
./gradlew clean build

# Run all checks
./gradlew check
```

### API Server Module
```bash
# Navigate to api-server first
cd api-server

# Build the API server
../gradlew build

# Run the API server
../gradlew bootRun

# Run from root directory
./gradlew :api-server:bootRun
```

### Docker Support
```bash
# Build container image
./gradlew bootBuildImage

# Run container
docker run --rm -p 8080:8080 resilience-retry:0.0.1-SNAPSHOT
```

## Code Style Guidelines

### Package Structure
- Follow standard Java package naming: `com.sumo.{module}.{layer}`
- Layers: `controller`, `client`, `service`, `config`, etc.
- Main application class in the root package of each module

### Import Organization
- Group imports: standard java, then third-party, then your own packages
- Use wildcard imports sparingly
- Keep imports organized alphabetically within groups

### Naming Conventions
- **Classes**: PascalCase (e.g., `ReallyGoodClient`, `ReliableApi`)
- **Methods**: camelCase (e.g., `getApiResponse()`, `web()`)
- **Variables**: camelCase (e.g., `client`, `lastRequest`)
- **Constants**: UPPER_SNAKE_CASE (e.g., `LOG`)
- **Packages**: lowercase with dots (e.g., `com.sumo.resilienceretry.client`)

### Spring Boot Specific Patterns
- Use `@Component` for service classes that should be auto-discovered
- Use `@RestController` for REST controllers with path mapping
- Use constructor injection (preferred over field injection)
- Use `WebClient.Builder` for WebClient configuration
- Apply `@CrossOrigin` where needed for CORS support

### Error Handling
- Use try-catch blocks for external service calls
- Log errors with appropriate levels (INFO, ERROR, etc.)
- Return meaningful error messages to callers
- Use SLF4J Logger with static final instance: `private static final Logger LOG = LoggerFactory.getLogger(ClassName.class);`

### Reactive Programming
- Use Project Reactor types (`Mono<T>`, `Flux<T>`) when working with WebClient
- Convert reactive types to blocking calls only when necessary (`.block()`)
- Use proper chaining of reactive operations with `.map()`, `.retrieve()`, etc.

### Configuration
- Use YAML configuration files (`.yaml` extension)
- Include application name in spring.application.name
- Keep configuration minimal and environment-specific

### Code Documentation
- No comments unless explicitly required
- Let self-documenting code speak for itself
- Use meaningful method and variable names instead of comments

### HTTP and REST
- Use proper HTTP methods and status codes
- Configure content types appropriately (`MediaType.TEXT_PLAIN`, etc.)
- Use RESTful path patterns in controllers
- Return `ResponseEntity<T>` for fine-grained HTTP response control

### Development Workflow
- Run tests frequently during development
- Check for linting/formatting issues before commits
- Ensure both modules can start successfully
- Test the interaction between client and API server

## Module Communication

The resilience-retry client communicates with the api-server on `localhost:8001` by default. When testing end-to-end functionality:
1. Start the API server first (`./gradlew :api-server:bootRun`)
2. Then start the client application (`./gradlew bootRun`)
3. Test endpoints at `http://localhost:8080/reliable/web`

## Critical Spring Boot Controller Annotation Rules

**IMPORTANT**: Many connection issues are caused by incorrect controller annotations:

1. **Always use separate annotations for controller and path mapping:**
   ```java
   // CORRECT
   @RestController
   @RequestMapping("/your-path")
   
   // INCORRECT (will cause 404 errors)
   @RestController("/your-path")
   ```

2. **Common mistake pattern:**
   - `@RestController("/reliable")` ❌ 
   - `@RestController` + `@RequestMapping("/reliable")` ✅

3. **This affects both modules:**
   - API server: `/questionable` endpoint
   - Client: `/reliable` endpoint

## Gradle Multi-Module Notes

- This is a multi-module Gradle project with independent build files
- Each module has its own dependencies and Spring Boot configuration
- Use module prefixes when running tasks from root (e.g., `:api-server:test`)
- Both modules share the same group and version configuration

## Additional Commands

### Code Quality Checks
```bash
# Check for dependency updates
./gradlew dependencyUpdates

# Generate dependency tree
./gradlew dependencies

# Check for unused dependencies
./gradlew dependencyAnalyze
```