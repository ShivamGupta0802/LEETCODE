class Solution {
    public int[] replaceElements(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];

        for (int i = 0; i < n - 1; i++) {
            int greatest = arr[i + 1];

            for (int j = i + 1; j < n; j++) {
                if (arr[j] > greatest) {
                    greatest = arr[j];
                }
            }

            result[i] = greatest;
        }

        result[n - 1] = -1;

        return result;
    }
}