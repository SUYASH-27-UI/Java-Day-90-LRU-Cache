# Java-Day-90-LRU-Cache
# Java Day 90 – LRU Cache Implementation

## Description
A Java application that implements a Least Recently Used (LRU) cache using LinkedHashMap. It automatically removes the least recently accessed entry when the cache reaches its maximum capacity.

## File
- `Main.java`

## Concepts Used
- LRU Cache Algorithm
- LinkedHashMap
- Generics
- Inheritance
- Method Overriding
- Cache Eviction

## Features
- Configurable cache capacity.
- Insert key-value pairs.
- Access stored values.
- Tracks recently accessed entries.
- Automatically removes the least recently used entry.

## How to Compile
```bash
javac Main.java
```

## How to Run
```bash
java Main
```

## Learning Outcome
Learned how LRU caching works and how LinkedHashMap can maintain access order and remove older entries automatically.

## Note
The cache stores data in memory and resets when the program restarts.
