# KDM - Kotlin Dependency Manager

A fast, native CLI tool for automating dependency management in Gradle Kotlin DSL projects.

## Features

- **Data-driven recipes**: Define library dependencies with version management and repository specifications
- **Multi-repository support**: Automatically resolves versions from Maven Central, Google Maven, and other repositories
- **Version catalog automation**: Updates `libs.versions.toml` with proper versioning
- **Module-aware**: Detects module types and injects dependencies into appropriate `build.gradle.kts` files
- **Native performance**: Built with GraalVM for lightning-fast startup times

## Installation

### From Source

```bash
git clone <repository-url>
cd kdm
./gradlew nativeCompile
# Copy the native binary 'kdm' to your PATH
```

### Pre-built Binaries

*(Coming soon)* Download pre-built native binaries for your platform.

## Usage

### Adding Dependencies

```bash
# Interactive mode - will prompt for module and configuration
kdm add retrofit

# Direct mode - specify module and configuration
kdm add retrofit -m app -c implementation

# Add to root module with default configuration
kdm add retrofit -m . -c api
```

### Available Libraries

Currently supported libraries (defined in `recipes.json`):

- `retrofit` - Type-safe HTTP client for Android
- `material` - Material Design components

## Recipe Format

Libraries are defined in JSON format with the following structure:

```json
{
  "library-alias": {
    "description": "Library description",
    "artifacts": [
      {
        "group": "com.example.library",
        "name": "artifact-name",
        "repository": "mavenCentral"
      }
    ],
    "tomlUpdates": {
      "versions": [{"key": "library", "value": "latest"}],
      "libraries": [{"alias": "library", "ref": "versions.library"}]
    },
    "dependencyTemplate": "implementation(libs.library)"
  }
}
```

## How It Works

1. **Load Recipe**: Reads library definition from `recipes.json`
2. **Version Resolution**: Queries appropriate repositories for latest versions
3. **TOML Updates**: Updates `gradle/libs.versions.toml` with versions and library references
4. **Module Injection**: Adds dependency to specified module's `build.gradle.kts`
5. **Sync Project**: Run `./gradlew dependencies` to sync your project

## Development

### Prerequisites

- Java 11+ (for building)
- GraalVM (for native compilation)

### Building

```bash
# Build JVM version
./gradlew build

# Build native binary
./gradlew nativeCompile
```

### Adding New Recipes

1. Add new library definition to `src/main/resources/recipes.json`
2. Implement repository support in `repositories/` if needed
3. Test with: `./gradlew build && ./gradlew nativeCompile`

## Contributing

1. Fork the repository
2. Create a feature branch
3. Add your recipe or improvement
4. Test thoroughly
5. Submit a pull request

## License

*(Add your license information here)*
