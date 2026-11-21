İşte projenin ana dizinindeki **`README.md`** dosyasına doğrudan yapıştırabileceğin, tüm benchmark sonuçlarını, mimari şemayı ve rapor açıklamalarını içeren **eksiksiz ve birleştirilmiş son hali**:

---

# 🔍 Inverted Index by Using Hash Tables

A high-performance, record-level inverted index search engine implemented from scratch in **Java**. 

This system indexes full-text document collections, strips custom delimiters, filters stop-words, and provides sub-microsecond full-text query resolution. Designed and implemented without relying on standard Java Collections (`HashMap`, `ArrayList`, `HashSet`), demonstrating low-level data structure mechanics, custom hash functions, open-addressing collision resolution, and clean Object-Oriented Design (ADT, Polymorphism, Template Method Pattern).

---

## 🏛️ Architecture & System Design

The architecture is built upon a **Two-Tier Nested Hash Table** where both the primary word dictionary and the secondary document-frequency postings are custom-built hash tables.

```
                              ┌───────────────────┐
                              │  <<interface>>    │
                              │   AdtHashTable    │
                              └─────────┬─────────┘
                                        │ implements
                              ┌─────────▼─────────┐
                              │   AbstractHash    │
                              └─────────┬─────────┘
                                        │ extends
                    ┌───────────────────┴───────────────────┐
                    ▼                                       ▼
       ┌────────────────────────┐              ┌────────────────────────┐
       │   LinearProbingHash    │              │   DoubleHashingHash    │
       └────────────────────────┘              └────────────────────────┘
```

### 1. Two-Tier Nested Mapping
- **Outer Table:** Maps each unique `Word (String)` to its dedicated document index bucket.
- **Inner Table (Bucket):** Maps each `Document ID (String)` to the word's `Frequency (Integer)` within that document.
- **Tombstone Mechanism:** Employs lazy deletion (`isDeleted` flag) to prevent breaking collision search chains during deletions.
- **Dynamic Resizing (Rehashing):** Dynamically doubles table capacity to the next prime number when reaching the threshold load factor ($\alpha \in \{0.5, 0.8\}$).

### 2. Hash Functions
- **Simple Summation Function (SSF):**  
  $$h(s) = \sum_{k=0}^{n-1} ch_k$$  
  Sums case-insensitive alphabetic values ($1 \dots 26$).
- **Polynomial Accumulation Function (PAF):**  
  $$h(s) = \sum_{k=0}^{n-1} ch_k \cdot z^{n-1-k}$$  
  Evaluated via **Horner's Rule** with prime constant $z = 33$ and modulo operations at each step to prevent integer overflow.

### 3. Collision Resolution Strategies
- **Linear Probing (LP):** Probes sequentially using $(h(k) + j) \pmod N$.
- **Double Hashing (DH):** Employs a secondary hash function $d(k) = q - (k \pmod q)$ where $q < N$ is prime, probing via $(h(k) + j \cdot d(k)) \pmod N$.

---

## 📊 Performance Matrix (Empirical Benchmark Results)

Evaluated on **2,225 BBC News articles** across 5 categories (*business, entertainment, politics, sport, tech*) and queried against **1,000 benchmark search terms**:

| Load Factor ($\alpha$) | Hash Function | Collision Handling | Collision Count | Indexing Time (ms) | Avg Search Time (ns) | Min Search Time (ns) | Max Search Time (ns) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| **$\alpha = 50\%$** | **SSF** | **LP** | 378,415,532 | 89,493 ms | 376,862.10 ns | 200 ns | 2,962,800 ns |
| **$\alpha = 50\%$** | **SSF** | **DH** | 7,716,127 | 12,970 ms | 24,677.20 ns | 100 ns | 187,100 ns |
| **$\alpha = 50\%$** | **PAF** | **LP** | **12,710** | **8,993 ms** | **327.20 ns** | 100 ns | 22,300 ns |
| **$\alpha = 50\%$** | **PAF** | **DH** | 19,543 | 9,561 ms | 456.00 ns | 100 ns | 12,600 ns |
| **$\alpha = 80\%$** | **SSF** | **LP** | 378,415,532 | 103,771 ms | 397,470.60 ns | 100 ns | 1,249,900 ns |
| **$\alpha = 80\%$** | **SSF** | **DH** | 8,942,753 | 17,479 ms | 30,210.70 ns | 100 ns | 89,800 ns |
| **$\alpha = 80\%$** | **PAF** | **LP** | **12,710** | **9,265 ms** | **354.70 ns** | 0 ns* | 19,600 ns |
| **$\alpha = 80\%$** | **PAF** | **DH** | 20,025 | 11,435 ms | 509.60 ns | 100 ns | 27,400 ns |

*\*Note: 0 ns occurs when keys are found on the primary probe ($j=0$) due to CPU L1 cache and high-precision timer tick granularity.*

---

## 🔬 Performance Analysis & Discussion

1. **PAF vs. SSF (Collision Elimination):**  
   - SSF produces heavy clustering and anagram collisions (e.g., words with identical letter sums), leading to **over 378 million collisions** and average query latencies around ~380 $\mu$s.
   - PAF distributes keys uniformly across the address space, reducing collisions by **99.99%** down to ~12,000 and dropping search latency to **~327 nanoseconds** (an **1,150x speedup**).
2. **Double Hashing vs. Linear Probing:**  
   - Under poor hash distributions (SSF), Double Hashing eliminated primary clustering, reducing collisions from 378M to 7.7M (a **98% reduction**).
3. **Impact of Load Factor:**  
   - Operating at $\alpha = 50\%$ yields lower collision rates and faster indexing times than $\alpha = 80\%$, reflecting the classical space-time trade-off.

---

## 📁 Repository Structure

```
.
├── src/
│   └── inverted_index_by_using_hashtable/
│       ├── AdtHashTable.java         # Interface defining hash table ADT operations
│       ├── AbstractHash.java         # Abstract base class implementing core hashing & resizing
│       ├── LinearProbingHash.java    # Linear Probing collision resolution
│       ├── DoubleHashingHash.java    # Double Hashing collision resolution with secondary hash d(k)
│       ├── HashEntries.java          # Key-Value container supporting Tombstone deletion
│       ├── InvertedIndex.java        # Record-Level Inverted Index business logic
│       ├── FileReader.java           # Custom tokenizer, delimiters handler & recursive loader
│       ├── PerformanceMonitor.java   # Automated 8-scenario benchmark runner & matrix printer
│       └── Main.java                 # Program entry point
├── bbc/                              # BBC News dataset (2,225 text articles)
├── 1000.txt                          # 1,000 search query terms for benchmarking
├── delimiters.txt                    # Delimiter specifications
├── stop_words_en.txt                 # Stop-words list
└── README.md                         # Project documentation
```

---

## 🚀 Compilation & Execution

### 1. Compile All Sources
```bash
javac -d bin src/inverted_index_by_using_hashtable/*.java
```

### 2. Run the Benchmark and Search Engine
```bash
java -cp bin inverted_index_by_using_hashtable.Main
```

### 3. Interactive Search Mode
Once the performance matrix completes, the interactive query console opens:
```text
> Search: football
148 documents found
14-sport_012.txt
8-sport_088.txt
3-business_104.txt
...

> Search: q
Program sonlandırıldı.
```

---

**Course:** CME 2201 - Data Structures  
**Institution:** Dokuz Eylül University  
**Implementation Language:** Java (Zero Collections Framework Dependency)
