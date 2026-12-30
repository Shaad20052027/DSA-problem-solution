class Solution {
    public int[] xorQueries(int[] arr, int[][] queries) {
        ArrayList<Integer> ans = new ArrayList<>();

        for(int[] query : queries) {
            int start = query[0];
            int end = query[1];

            int xor = 0;

            for(int i = start; i <= end; i++) {
                xor ^= arr[i];  // nums[i] → arr[i]
            }

            ans.add(xor);
        }

        // Convert ArrayList<Integer> to int[]
        return ans.stream()
                  .mapToInt(Integer::intValue)
                  .toArray();
    }
}