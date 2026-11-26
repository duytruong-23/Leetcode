public class Solution {

    public int jump(int[] nums) {
        int[] memo = new int[nums.length];
        return helper(0, nums, memo);
    }

    private int helper(int i, int[] nums, int[] memo) {
        if (i > nums.length - 1 || nums.length == 1) {
            return 0;
        }

        if (nums[i] != 0 && i + nums[i] >= nums.length - 1) {
            return 1;
        }

        if (memo[i] != 0) {
            return memo[i];
        }

        int min = nums.length - 1;
        for (int j = i + 1; j <= i + nums[i]; j++) {
            min = Math.min(min, helper(j, nums, memo) + 1);
        }

        memo[i] = min;
        return min;
    }

    /**
     * InnerSolution
     */
    public class BottomUpSolution {
        public int jump(int[] nums) {
            int n = nums.length;

            if (n == 1) {
                return 0;
            }

            int[] memo = new int[n];

            for (int i = n - 2; i >= 0; i--) {
                helper(nums, i, memo);
            }

            return memo[0];
        }

        private void helper(int[] nums, int i, int[] memo) {
            if (i < 0) {
                return;
            }

            if (i + nums[i] >= nums.length - 1) {
                memo[i] = 1;
                return;
            }

            int min = nums.length - 1;
            for (int j = i + 1; j <= i + nums[i]; j++) {
                min = Math.min(min, memo[j] + 1);
            }

            memo[i] = min;
        }

    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = { 2, 3, 1, 1, 4 };

        System.out.println(solution.jump(nums));
    }
}