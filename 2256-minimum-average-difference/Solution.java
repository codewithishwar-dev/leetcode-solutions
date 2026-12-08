
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long totalSum = 0;

        // Calculate total sum
        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minDifference = Long.MAX_VALUE;
        int result = 0;

        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];

            // Average of first i + 1 elements
            long leftAverage = prefixSum / (i + 1);

            // Average of remaining elements
            long rightAverage = 0;

            if (i < n - 1) {
                long suffixSum = totalSum - prefixSum;
                rightAverage = suffixSum / (n - i - 1);
            }

            // Calculate absolute difference
            long difference = Math.abs(leftAverage - rightAverage);

            // Update minimum difference
            if (difference < minDifference) {
                minDifference = difference;
                result = i;
            }
        }

        return result;
    }
}
