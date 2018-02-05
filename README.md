# Mediator in Kotlin

**Pattern type:** Behavioral (GoF).

A dialog mediates changes from two text fields and enables submission when both are filled.

## Design tradeoff

Fields can be reused independently. The dialog becomes responsible for cross-field rules.

## Big O complexity

Each edit and validation uses O(1) time and extra space for two empty-string checks.

## Run the example and tests

With the Kotlin/JVM command-line compiler and a JDK installed, run

```sh
kotlinc MediatorExample.kt PatternTest.kt -d example.jar
kotlin -classpath example.jar MediatorExampleKt
kotlin -classpath example.jar PatternTest
```

Example output

```text
true
```
