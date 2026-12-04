class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int[] pair : nums1) map.put(pair[0], pair[1]);

        for (int[] pair : nums2) {
            map.merge(pair[0], pair[1], (a, b) -> a + b);
        }

        int[][] result = new int[map.size()][2];

        int i = 0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            result[i++] = new int[] {entry.getKey(), entry.getValue()};
        }

        Arrays.sort(result, (a, b) -> a[0] - b[0]);

        return result;
    }
}
