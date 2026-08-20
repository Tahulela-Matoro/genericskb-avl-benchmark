# GenericsKB AVL Benchmark

A Java command-line app that loads a knowledge base of generic statements
into an AVL tree, supports querying it by term, and benchmarks insert/search
cost across a range of sample sizes. Built for the UCT CSC2001F data
structures course (see `CSC2001F-2024-DSAssignment1.pdf` for the brief and
`REPORT.pdf` for the write-up of the benchmark results).

## Features

- Load a tab-separated knowledge base file (`term`, `statement`, `confidence score`) into a self-balancing AVL tree
- Query by term against a file of search terms, printing the matching statement or a not-found message
- Benchmark mode: measures average insert/search operation counts as the tree grows from 5 to 50,000 entries

## Project structure

```
src/    Java source
bin/    compiled classes (generated, gitignored)
doc/    Javadoc HTML (generated, gitignored)
```

- `BinaryTree`, `BinaryTreeNode`, `BTQueue`, `BTQueueNode`, `AVLTree`, `AVLTreeTest` —
  generic tree/queue data structures, **base code provided by the course
  (Hussein Suleman)**, included here so the project builds and runs as submitted
- `Statements` — a single knowledge base entry (term, sentence, confidence score)
- `DataBase` — loads the knowledge base into an `AVLTree`, resolves queries against it, and runs the sample-size benchmark
- `Welcome` — entry point / menu

## Build & run

Requires a JDK on your `PATH`.

```
make            # compile everything into bin/
make run        # run the app (java -cp bin Welcome)
make javadoc    # generate Javadoc into doc/
make clean      # remove compiled classes
```

When prompted, choose:
1. **normal** — load the knowledge base and resolve every query in `GenericsKB-queries.txt`
2. **test query** — same, against the small `QueriesTest.txt` sample
3. **experiment** — run the insert/search benchmark across sample sizes (results summarized in `REPORT.pdf`)

## Data

`GenericsKB.txt` is a tab-separated file from the
[GenericsKB dataset](https://allenai.org/data/genericskb) (term, generic
statement, confidence score). `GenericsKB-queries.txt` and `QueriesTest.txt`
are lists of terms to look up against it.
