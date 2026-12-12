# Patient ID Lookup and Range Search

This Java exercise uses a TreeSet to simulate ordered leaf storage in a B+ tree. It covers insertion, membership tests, inclusive range queries and sorted traversal. Java’s collection handles the tree structure.

## Example

For the supplied IDs, a range from 5010 through 5020 includes 5010, 5015 and 5020. The two true flags in `subSet` include both endpoints.

## Run with a JDK

If the first line starts with `public import`, remove `public` before compiling.

From the repository root, compile and run [the example](HospitalPatientBPlusTree.java).

```sh
javac HospitalPatientBPlusTree.java
java HospitalPatientBPlusTree
```
