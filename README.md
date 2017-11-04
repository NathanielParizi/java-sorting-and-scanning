# Sorting and scanning in Java

## Merge Intervals

Sort closed intervals by start value. Once sorted, only the last merged interval can overlap the next one. Extend its end if they overlap, or start a new interval if there is a gap. Intervals sharing an endpoint merge, so `[8, 10]` and `[10, 12]` become `[8, 12]`.

## 3Sum

Find unique triples of values that sum to zero. Sort the numbers, fix one value, then scan the remaining suffix with two pointers. If the sum is negative, advancing the left pointer increases or preserves it. If positive, moving the right pointer back decreases or preserves it. Skip repeated values to avoid duplicate triples. The code adds using a Java long to handle sums outside the int range.

## Big O complexity

Here, n is the number of input intervals or integers, and k is the number of returned triples. Both methods sort a copy to preserve the input.

| Example | Scan after sorting | Total time | Auxiliary space | Output space |
| --- | --- | --- | --- | --- |
| Merge Intervals | O(n) | O(n log n) | O(n) | O(n) worst case |
| 3Sum | O(n) per fixed value | O(n²) | O(n) | O(k) |

## Run

```sh
javac SortingAndScanning.java
java SortingAndScanning
```

Expected output

```text
[[1, 6], [8, 12]]
[[-1, -1, 2], [-1, 0, 1]]
```
