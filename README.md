# Java Developer Portal (Maven 3.8.8)

A beginner-friendly Java repository with Hello World, **Maven 3.8.8** as the primary build tool, an optional **Gradle** setup, and foundational Data Structures & Algorithms (DSA) examples for your developer portal.

**Repository:** [java-developer-portal-maven388](https://github.com/IshikaPanwar/java-developer-portal-maven388)

## Java Version

This project targets **Java 17** (LTS). Set `JAVA_HOME` to a JDK 17 installation before building or running.

Verify your version:

```bash
java -version
```

You should see version `17` or higher.

## Build Tools

| Tool   | Version   | Role                                      |
|--------|-----------|-------------------------------------------|
| Maven  | **3.8.8** | Primary build tool (`pom.xml`)            |
| Gradle | **8.0**   | Alternative setup (`build.gradle` + wrapper) |

## Maven 3.8.8 Setup

1. Download [Apache Maven 3.8.8](https://archive.apache.org/dist/maven/maven-3/3.8.8/binaries/apache-maven-3.8.8-bin.zip).
2. Extract and add the `bin` folder to your system `PATH`.
3. Confirm the version:

```bash
mvn -version
```

Expected output includes `Apache Maven 3.8.8` and `Java version: 17`.

> This project uses the Maven Enforcer Plugin to require Maven **3.8.8** (versions 3.8.8 up to, but not including, 3.9.0).

## Gradle Setup

The repository includes a Gradle Wrapper so you do not need Gradle installed globally.

**Windows:**

```bash
gradlew.bat -version
gradlew.bat clean build
```

**macOS / Linux:**

```bash
./gradlew -version
./gradlew clean build
```

## Project Structure

```
java-developer-portal-maven388/
├── README.md
├── .gitignore
├── pom.xml
├── build.gradle
├── settings.gradle
├── gradlew.bat
└── src/main/java/com/example/
    ├── HelloWorld.java
    ├── ArrayExample.java
    ├── BinarySearch.java
    ├── BubbleSort.java
    ├── LinkedListExample.java
    ├── StackExample.java
    └── QueueExample.java
```

## Branches

| Branch         | Focus                                           |
|----------------|-------------------------------------------------|
| `main`         | Complete project (Maven + Gradle + all examples) |
| `hello-world`  | Getting started with `HelloWorld`               |
| `dsa-basics`   | Data structures and algorithms examples         |
| `maven-setup`  | Maven 3.8.8 build configuration only            |
| `gradle-setup` | Gradle build configuration + all source code  |

## How to Compile and Run (Maven)

**Prerequisites:** JDK 17 and Maven 3.8.8.

```bash
# Compile
mvn clean compile

# Run HelloWorld (default main class)
mvn exec:java

# Run a specific example
mvn exec:java -Dexec.mainClass="com.example.ArrayExample"
mvn exec:java -Dexec.mainClass="com.example.BinarySearch"
mvn exec:java -Dexec.mainClass="com.example.BubbleSort"
mvn exec:java -Dexec.mainClass="com.example.LinkedListExample"
mvn exec:java -Dexec.mainClass="com.example.StackExample"
mvn exec:java -Dexec.mainClass="com.example.QueueExample"
```

## How to Compile and Run (Gradle)

```bash
# Windows
gradlew.bat clean build
gradlew.bat run

# Run a specific example
gradlew.bat runExample -PmainClass=com.example.BinarySearch
```

## DSA Examples

| Class                | Topic                                      |
|----------------------|--------------------------------------------|
| `HelloWorld`         | First program; portal welcome message      |
| `ArrayExample`       | Arrays, loops, finding maximum value       |
| `BubbleSort`         | Simple adjacent-swap sorting               |
| `BinarySearch`       | Search in a sorted array                   |
| `LinkedListExample`  | Singly linked list from scratch            |
| `StackExample`       | LIFO stack (`Deque`)                       |
| `QueueExample`       | FIFO queue (`Queue`)                       |

## Quick Start

1. Clone the repository:

   ```bash
   git clone https://github.com/IshikaPanwar/java-developer-portal-maven388.git
   cd java-developer-portal-maven388
   ```

2. Install JDK 17 and Maven 3.8.8.
3. Run with Maven: `mvn clean compile exec:java`
4. Or run with Gradle: `gradlew.bat run` (Windows)

## License

Provided for learning and use in the developer portal.
