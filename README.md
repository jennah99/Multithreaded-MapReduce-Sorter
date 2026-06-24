# Multithreaded MapReduce Sorter

**Course:** Concurrent Programming (CS 4348) — The University of Texas at Dallas

## Project Description

This project implements a multithreaded string sorting application in Java using concurrency concepts and synchronization primitives. The application demonstrates producer-consumer communication between threads while maintaining a sorted collection of strings during execution.

The project was completed using instructor-provided starter code, with the multithreading logic and synchronization mechanisms implemented as part of the assignment.

## Project Objectives

* Implement multithreaded programming in Java
* Apply thread synchronization using Java monitors
* Coordinate communication between producer and consumer threads
* Maintain a sorted collection while processing input concurrently
* Ensure thread-safe execution without race conditions

## Key Features

* Multithreaded string processing
* Producer-consumer thread communication
* Thread synchronization using `synchronized`, `wait()`, and `notify()`
* Incremental insertion into a sorted list
* Concurrent processing using Java Runnable threads
* Unit testing for correctness

## Concepts Demonstrated

* Java Threads
* Runnable Interface
* Synchronization
* Producer-Consumer Pattern
* Thread Communication
* Mutual Exclusion
* Concurrent Programming

## My Contributions

This project was completed using instructor-provided starter code. My work focused on implementing the multithreading functionality, synchronization logic, and concurrent string-sorting behavior while ensuring correct communication between threads.

## Technologies Used

* Java
* Gradle
* JUnit

## Repository Files

* `LetterSorter.java` — Thread implementation responsible for synchronized string processing
* `MapReduceStringSort.java` — Main application and multithreading workflow
* `src/test/` — Unit tests for functionality and correctness
* `build.gradle.kts` — Gradle build configuration

## How to Run

Clone the repository:

```bash
git clone https://github.com/jennah99/Multithreaded-MapReduce-Sorter.git
cd Multithreaded-MapReduce-Sorter
```

Build the project:

```bash
./gradlew build
```

Run the application:

```bash
./gradlew run
```

Run the test suite:

```bash
./gradlew test
```

## Learning Outcomes

Through this project, I gained hands-on experience with concurrent programming in Java, thread synchronization, and safe communication between multiple threads. The assignment strengthened my understanding of producer-consumer workflows, race condition prevention, and designing thread-safe applications.
