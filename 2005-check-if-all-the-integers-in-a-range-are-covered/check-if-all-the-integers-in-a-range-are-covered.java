class Solution {
    public boolean isCovered(int[][] ranges, int left, int right) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Initialize required numbers
        for (int i = left; i <= right; i++) {
            map.put(i, 0);
        }

        // Mark covered numbers
        for (int[] range : ranges) {
            int start = range[0];
            int end = range[1];

            for (int i = start; i <= end; i++) {
                if (map.containsKey(i)) {
                    map.put(i, 1);
                }
            }
        }

        // Check whether all numbers are covered
        for (int i = left; i <= right; i++) {
            if (map.get(i) == 0) {
                return false;
            }
        }

        return true;
    }
}