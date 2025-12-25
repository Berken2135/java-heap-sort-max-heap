# Heap Sort (Max Heap) – Java

This repository contains a **Heap Sort** implementation in Java using a **Max Heap**.

The code prints intermediate steps to clearly show:
- Max heap construction
- Swap operations
- Heapify process after each extraction

This makes the algorithm easier to understand and debug.

---

## Algorithm Overview

Heap Sort works in two main phases:

1. **Build a Max Heap**
    - The largest element is placed at the root.

2. **Repeatedly extract the maximum**
    - Swap the root with the last element.
    - Reduce heap size.
    - Restore heap property using `heapify`.

---

## Features

- Step-by-step console output
- Explicit swap messages
- Recursive heapify implementation
- In-place sorting (no extra array)

---

## How to Run

### Compile
```bash
javac MaxHeapSortStepByStep.java
```