class Solution {
    public int longestSubarray(int[] nums) {
        int maxLength = 0, countZero = 0;
        int i = 0, j = 0;
        int n = nums.length;
        while(j < n){
            if(nums[j] == 0){
                countZero++;
            }
            while(countZero > 1){
                if(nums[i] == 0){
                    countZero--;
                }
                i++;
            }
            maxLength = Math.max(maxLength, j - i);
            j++;
        }
        return maxLength;
    }
}