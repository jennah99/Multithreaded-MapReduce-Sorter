# Multithreaded MapReduce Sorter

**Course:** SE 4348 – Operating Systems Concepts — The University of Texas at Dallas

## Project Description

This project implements a multithreaded string sorting application in Java using operating systems concepts such as concurrency, thread synchronization, and inter-thread communication. The application demonstrates a producer-consumer workflow where multiple threads coordinate to process and maintain a sorted collection of strings safely and efficiently.

The project was completed using instructor-provided starter code, with the multithreading logic, synchronization mechanisms, and concurrent processing functionality implemented as part of the assignment.

## Project Objectives

* Implement concurrent programming using Java threads
* Apply synchronization techniques to coordinate multiple threads
* Demonstrate producer-consumer communication
* Maintain a thread-safe sorted collection of strings
* Prevent race conditions during concurrent execution

## Key Features

* Multithreaded string processing
* Producer-consumer architecture
* Thread synchronization using `synchronized`, `wait()`, and `notify()`
* Concurrent insertion into a sorted collection
* Java `Runnable` implementation
* Automated unit testing

## Concepts Demonstrated

* Java Threads
* Concurrent Programming
* Thread Synchronization
* Producer-Consumer Pattern
* Mutual Exclusion
* Thread Communication
* Operating Systems Concepts

## My Contributions

This project was completed using instructor-provided starter code. My work focused on implementing the multithreading functionality, synchronization logic, and concurrent string-sorting behavior while ensuring safe communication between producer and consumer threads.

## Technologies Used

* Java
* Gradle
* JUnit

## Repository Files

* `LetterSorter.java` — Thread implementation responsible for synchronized string processing
* `MapReduceStringSort.java` — Main application and concurrent sorting workflow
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

Through this project, I gained hands-on experience with concurrent programming, thread synchronization, and producer-consumer communication in Java. The project strengthened my understanding of operating systems concepts, race condition prevention, and the design of thread-safe applications.
