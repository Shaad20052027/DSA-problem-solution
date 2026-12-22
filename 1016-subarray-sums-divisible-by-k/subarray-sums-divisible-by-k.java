class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int prefixsum = 0;
        int ans = 0;
        for(int i : nums){
            prefixsum += i;
            int rem = prefixsum % k;
            if(rem < 0){
                rem += k;
            }
            if(map.containsKey(rem)){
                ans += map.get(rem);
            }
            map.put(rem, map.getOrDefault(rem, 0) + 1);
        }
        return ans;
    }
}