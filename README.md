# EIU Online Judge (EIU OJ) Java Solutions

This repository contains standalone Java solutions and reusable algorithm/I/O templates for competitive programming and academic coursework problems on the **[Eastern International University Online Judge (EIU OJ)](https://oj.eiu.edu.vn/)**.

> **📅 Last Updated:** August 16, 2026

---

## 📁 Repository Organization

Solutions are organized directly by academic subject area, with reusable traversal and I/O templates located in `sample/`:

```text
solutions/
├── applied-math/          (60 solutions - Applied Math in Computing)
├── discrete-math/         (64 solutions - Discrete Mathematics)
├── dsa/                   (64 solutions - Data Structures & Algorithms)
├── intro-programming/     (5 solutions  - Introduction to Programming)
└── sample/                (4 template files - Graph traversal & Fast I/O readers)
```

- **Total Solutions:** 193 problem solution files
- **Total Templates:** 4 reusable template files
- **Grand Total:** 197 Java files (100% verified & compiled)

### 🧪 Reusable Templates (`sample/`)
Contains standalone, ready-to-use graph algorithms and custom readers:
- **`InputReader.java`**: Standalone fast I/O reader based on `BufferedReader` & `StringTokenizer`.
- **`FastScanner.java`**: Standalone extreme-performance byte-buffer reader based on `InputStream`.
- **`BFS_Sample.java`**: Breadth-First Search traversal template.
- **`DFS_Sample.java`**: Depth-First Search traversal template.

---

## ⚡ Reader Implementations & Performance Evaluation

Choosing the right input reader is critical to avoid **Time Limit Exceeded (TLE)** verdicts on [EIU OJ](https://oj.eiu.edu.vn/). Below is an evaluation of the reader implementations used across this repository:

| Reader | Location | Implementation Detail | Execution Speed ($10^5$ inputs) | Verdict / Recommended Usage |
|---|---|---|---|---|
| **Standard `Scanner`** | `java.util.Scanner` | Java built-in Regex scanner | ~0.5s – 1.2s | Suitable only for simple/introductory problems ($N \le 10^4$). High regex & sync overhead. |
| **`InputReader`** | [`sample/InputReader.java`](sample/InputReader.java) | `BufferedReader` + `StringTokenizer` | ~0.05s – 0.15s | **5x–8x faster**. Standard choice for competitive programming ($N \ge 10^5$). |
| **`FastScanner`** | [`sample/FastScanner.java`](sample/FastScanner.java) | `InputStream` 64KB byte-buffer parsing | ~0.02s – 0.08s | **10x–15x faster**. Extreme performance for massive input streams ($N \ge 10^6$). |

---

## 🏷️ Solution Naming & Versioning Conventions

Solutions follow the official problem codes assigned on [EIU OJ](https://oj.eiu.edu.vn/) (typically prefixed with `EI` or `EIU`):

- **`EI<PROBLEM>.java`**  
  Canonical and latest solution implementation for the problem.

- **`EI<PROBLEM>_<ALGORITHM>.java`** (e.g., `EIBIPARTITE_BFS.java`, `EICHTTRE_DSU.java`, `EIMINDISTA_DIJSKTRA_VER1.java`, `EIUDFSPATH1_PARENT.java`, `EIUMEDARRAY4_PRIORITYQUEUE.java`)  
  Meaningful alternate implementations utilizing specific algorithms or data structures.

- **`EI<PROBLEM>_VER1.java` / `EI<PROBLEM>_VER2.java`** (e.g., `EICARDSYS_VER1.java`, `EIUGIFTS_VER1.java`, `EIUCIRCUIT_VER1.java`)  
  Standardized versioned implementations retained for comparative analysis.

---

## 🚀 How to Run Solutions

Each `.java` file is a standalone executable program containing its own `main` method.

### Compile and Run

```bash
# Example: Compiling and running a DSA solution
cd dsa
javac EIUBISEA.java
java EIUBISEA
```
