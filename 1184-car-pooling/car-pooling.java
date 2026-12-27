class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for(int[] trip : trips){
            int tpassenger = trip[0];
            int start = trip[1];
            int end = trip[2];

            map.put(start, map.getOrDefault(start, 0) + tpassenger);
            map.put(end, map.getOrDefault(end, 0) - tpassenger);
        }
        int cSum = 0;
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            cSum += entry.getValue();
            if(cSum > capacity){
                return false;
            }
        }
        return true;
    }
}