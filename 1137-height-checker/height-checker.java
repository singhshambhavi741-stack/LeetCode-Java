
class Solution {
    public int heightChecker(int[] heights) {

        int n = heights.length;

        // Copy original array
        int[] sorted = heights.clone();

        // Bubble Sort
        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - 1 - i; j++) {

                if (sorted[j] > sorted[j + 1]) {

                    int temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }

        // Count mismatches
        int count = 0;

        for (int i = 0; i < n; i++) {

            if (heights[i] != sorted[i]) {
                count++;
            }
        }

        return count;
    }
}
