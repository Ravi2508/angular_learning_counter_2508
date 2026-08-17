# Apache Kafka Basics

**Apache Kafka is an open-source, distributed event streaming platform** used to collect, process, store, and analyze data feeds at scale. It acts as a central nervous system for data, allowing different applications to publish and subscribe to continuous streams of records.

---

## Core Concepts

* **Events**: A record or piece of data that captures "something that happened" in a system (e.g., a payment transaction or sensor reading).
* **Producers**: Client applications that publish (write) events to Kafka.
* **Consumers**: Client applications that subscribe to (read and process) these events.
* **Topics**: Categories or folder names used to organize events; producers write to them, and consumers read from them.
* **Partitions**: Sub-divisions of a topic spread across multiple servers to allow scalability and parallel reading.
* **Offsets**: Sequential ID numbers assigned to each event within a partition, ensuring strict ordering of data.
* **Brokers**: The individual servers that make up the storage and management layer of a Kafka cluster.

---

## Key Benefits

* **High Throughput**: Handles millions of messages per second with minimal overhead.
* **Scalability**: Scales horizontally by adding more servers without downtime.
* **Fault Tolerance**: Replicates data across multiple brokers to prevent data loss.
* **Permanent Storage**: Retains data on disk for a configurable amount of time, allowing consumers to re-read past events.
