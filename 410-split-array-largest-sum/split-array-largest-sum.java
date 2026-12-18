class Solution {
    public int splitArray(int[] nums, int k) {
        int low = Arrays.stream(nums).max().getAsInt();
        int high = Arrays.stream(nums).sum();
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int part = countPartition(nums, mid);
            if (part <= k) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    int countPartition(int[] nums, int maxSum) {
        int partition = 1, sum = 0;
        for (int num : nums) {
            if (num + sum > maxSum) {
                partition++;
                sum = num;

            } else {
                sum += num;
            }
        }
        return partition;
    }
}