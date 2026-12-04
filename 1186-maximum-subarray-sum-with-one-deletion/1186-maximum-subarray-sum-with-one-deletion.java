class Solution {
    public int maximumSum(int[] arr) {
        int n = arr.length;
        int[] prev = new int[n];
        int[] suff = new int[n];

        // Maximum subarray sum ending at each index
        prev[0] = arr[0];
        for (int i = 1; i < n; i++) {
            prev[i] = Math.max(arr[i], arr[i] + prev[i - 1]);
        }
        // Maximum subarray sum starting at each index
        suff[n - 1] = arr[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suff[i] = Math.max(arr[i], arr[i] + suff[i + 1]);
        }
        // Case 1: No deletion
        int max = prev[0];
        for (int i = 0; i < n; i++) {
            max = Math.max(max, prev[i]);
        }
        // Case 2: Delete one element
        for (int i = 1; i < n - 1; i++) {
            max = Math.max(max, prev[i - 1] + suff[i + 1]);
        }
        return max;
    }
}