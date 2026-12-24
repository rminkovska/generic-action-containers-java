# generic-action-containers-java

Custom generic containers and iterators in Java for managing actions and measures, built from scratch without arrays, casts, raw types, or standard collections.

## Overview

This project models a type-safe, generic container framework for managing actions/measures (`Action`, `Local`, `Global`) and call-counting test doubles (`Check`, `BackCheck`). Unlike standard `java.util.Map` implementations, all key lookups and uniqueness checks are strictly based on **reference identity** (`==`) rather than `equals()`.

## Architecture

### Core Interfaces
* **`Entity<D, E>`** – Immutable-style entity supporting `plus(D d)` and `minus(D d)` operations.
* **`Store<K, V>`** – Identity-based key-value store with `stored(K k)` and `store(K k, V v)`.
* **`Set2I<D, K, E>`** – Extends `Iterable<D>`. A dual-entry container managing elements of type `D` (subtype of `Store`) and keys of type `K`, providing specialized iterators (`iteratorAll`, `iterator(K)`, `iteratorNull(K)`, `iterator`, `second`) with full `remove()` support.

### Containers
* **`Set<D>`** – List-backed generic set implementing `Entity` and `Iterable<D>`, preserving insertion order.
* **`Set2<D, K, E>`** – Implementation of `Set2I`.
* **`ESet<D, K, E>`** – Implementation of `Set2I` where `E` is bounded by `Entity`, adding bulk `plus()` and `minus()` operations across stored entries.

### Domain & Test Classes
* **`Action<K>`** – Represents an action/measure implementing `Store<K, Set<Action<K>>>`.
  * **`Local<K>`** – Subtype of `Action` with an `area()` method (in $m^2$).
  * **`Global<K>`** – Subtype of `Action` with a `duration()` method (time span description).
* **`Check<V>`** – Call-counting test double implementing `Store<Check<V>, V>`. Increments the target's counter by `1000000` and the key's counter by `1` on each `stored(k)` call.
* **`BackCheck`** – Non-generic variant of `Check` implementing `Store<BackCheck, Set<BackCheck>>`.

## Constraints

To strictly enforce compile-time type safety via Java generics and custom data structures, the following rules apply to all source files (except `Test.java`, where arrays and standard collections are permitted for testing):
* No arrays
* No Java Collections Framework classes
* No raw types
* No casts or dynamic type checks (`instanceof`)
* No `@SuppressWarnings`
* No overriding `equals()` or `hashCode()`

## Build & Run

Clone the repository and navigate into the project directory (or download and extract the ZIP from the green **Code** button on GitHub):

```bash
git clone [https://github.com/rminkovska/generic-action-containers-java.git](https://github.com/rminkovska/generic-action-containers-java.git)
cd generic-action-containers-java

Compile with strict generic checks enabled:

```bash
javac -Xlint:unchecked *.java
