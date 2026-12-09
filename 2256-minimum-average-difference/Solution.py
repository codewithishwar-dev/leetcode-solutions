
class Solution:
    def minimumAverageDifference(self, nums: List[int]) -> int:
        n = len(nums)
        total_sum = sum(nums)

        prefix_sum = 0
        min_difference = float('inf')
        result = 0

        for i in range(n):
            prefix_sum += nums[i]

            left_average = prefix_sum // (i + 1)

            if i < n - 1:
                suffix_sum = total_sum - prefix_sum
                right_average = suffix_sum // (n - i - 1)
            else:
                right_average = 0

            difference = abs(left_average - right_average)

            if difference < min_difference:
                min_difference = difference
                result = i

        return result
