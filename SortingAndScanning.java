import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortingAndScanning {
    // Closed intervals [start, end]. Time O(n log n), auxiliary space O(n).
    static int[][] mergeIntervals(int[][] intervals) {
        int[][] sorted = intervals.clone();
        Arrays.sort(sorted, Comparator.comparingInt(interval -> interval[0]));
        List<int[]> merged = new ArrayList<>();
        for (int[] interval : sorted) {
            if (merged.isEmpty() || interval[0] > merged.get(merged.size() - 1)[1]) {
                merged.add(interval.clone());
            } else {
                int[] last = merged.get(merged.size() - 1);
                last[1] = Math.max(last[1], interval[1]);
            }
        }
        return merged.toArray(new int[merged.size()][]);
    }

    // Unique zero-sum triples. Time O(n^2), space O(n + k) for k results.
    static List<List<Integer>> threeSum(int[] values) {
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        List<List<Integer>> triples = new ArrayList<>();
        for (int i = 0; i < sorted.length - 2; i++) {
            if (sorted[i] > 0) break;
            if (i > 0 && sorted[i] == sorted[i - 1]) continue;
            int left = i + 1;
            int right = sorted.length - 1;
            while (left < right) {
                long sum = (long) sorted[i] + sorted[left] + sorted[right];
                if (sum < 0) {
                    left++;
                } else if (sum > 0) {
                    right--;
                } else {
                    triples.add(Arrays.asList(sorted[i], sorted[left], sorted[right]));
                    int low = sorted[left];
                    int high = sorted[right];
                    while (left < right && sorted[left] == low) left++;
                    while (left < right && sorted[right] == high) right--;
                }
            }
        }
        return triples;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(mergeIntervals(new int[][] {
            {8, 10}, {2, 6}, {1, 3}, {10, 12}
        })));
        System.out.println(threeSum(new int[] {-1, 0, 1, 2, -1, -4}));
    }
}
