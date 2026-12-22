class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int ans = 0;
        int prefixsum = 0;
        for(int i : nums){
            prefixsum += i;
            int target = prefixsum - goal;
            if(map.containsKey(target)){
                ans += map.get(target);
            }
            map.put(prefixsum, map.getOrDefault(prefixsum, 0) + 1);
        }
        return ans;
    }
}