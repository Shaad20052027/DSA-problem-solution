class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int start = 1;
        int end = Arrays.stream(nums).max().getAsInt();
        while(start <= end){
            int mid = start + (end - start) / 2;
            int min = findDiv(nums, mid);
            if(min <= threshold){
               end = mid - 1; 
            }else{
                start = mid + 1;
            }
        }
        return start;
    }
    int findDiv(int[] nums, int mid){
        int sum = 0;
        for(int i = 0; i < nums.length; i++){
            sum += (int)Math.ceil((double)nums[i]/mid);
        }
        return sum;
    }
}