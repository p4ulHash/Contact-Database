# ? Java Contact Manager

> A custom contact management system implementing open and closed hash tables to store and retrieve data efficiently.

## ? About The Project
This project was developed as part of an Algorithms and Data Structures university course. It demonstrates the fundamental concepts of hashing by mapping large input sets to smaller target sets, significantly reducing iteration times during data retrieval.

### ? The Assignment
The primary objective was to build custom hash tables from scratch to manage `Contact` objects. The system is designed under the assumption that each contact has a unique email address, which serves as the primary search key.

**Key Implementations:**
* **Open Hashing (`AuDOpenHashTable`):** Implements a hash table where index collisions are resolved by storing multiple contacts in a `LinkedList` at the corresponding array index.
* **Closed Hashing (`AuDClosedHashTable`):** Implements a hash table where each entry holds exactly one contact. Collisions are handled via linear probing, recalculating the hash value in both directions until an empty slot is found.
* **Data Integrity:** Manages deleted entries in closed hashing using a dedicated boolean array to ensure that linear probing continues correctly during subsequent search operations.
* **Core Operations:** Robust implementation of `insert`, `remove`, and `getContact` methods, including strict exception handling (e.g., throwing a `NoSuchElementException` when a requested email address cannot be found).

## ?? Built With
* **Language:** Java
* **IDE:** IntelliJ IDEA
* **Core Concepts:** Data Structures, Hashing Algorithms, Collision Resolution (Linear Probing / Chaining), Exception Handling

## ? Getting Started
1. Clone the repository: `git clone https://github.com/dein-github-name/Contact-Database.git`
2. Open the project in IntelliJ IDEA.
3. Run the application via the `ContactDatabase` main class to execute the internal tests and see the hash tables in action.

## ? Author
**Paul Lang**
* GitHub: p4ulHash(https://github.com/p4ulHash)