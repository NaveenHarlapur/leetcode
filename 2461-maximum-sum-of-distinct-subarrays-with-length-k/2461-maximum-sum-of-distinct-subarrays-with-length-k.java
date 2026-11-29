class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int low = 0, high = k - 1;
        long sum = 0, max = 0;
        Map<Integer, Integer> freq = new HashMap<>();
        for (int i = low; i <= high; i++) {
            sum += nums[i];
            freq.put(nums[i], freq.getOrDefault(nums[i], 0) + 1);
        }
        while (high < nums.length) {
            if (freq.size() == k) {
                max = Math.max(sum, max);
            }
            int left = nums[low];
            sum -= left;
            freq.put(left, freq.get(left) - 1);
            if (freq.get(left) == 0) {
                freq.remove(left);
            }

            low++;
            high++;

            if (high == nums.length) break;

            sum += nums[high];
            freq.put(nums[high], freq.getOrDefault(nums[high], 0) + 1);
        }

        return max;
    }
}