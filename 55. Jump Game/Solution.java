class Solution {
    public boolean canJump(int[] nums) {
        // return canJumpTopDown(nums, 0);

        // return canJumpTopDownWithMemo(nums, new Boolean[nums.length], 0);

        return canJumpBottomUp(nums, new boolean[nums.length]);
    }

    private boolean canJumpTopDown(int[] nums, int i) {
        if (i >= nums.length) {
            return false;
        }

        if (i + nums[i] >= nums.length - 1) {
            return true;
        }

        boolean canJump = false;
        for (int j = 1; j <= nums[i]; j++) {
            canJump = canJump || canJumpTopDown(nums, i + j);
        }

        return canJump;
    }

    private boolean canJumpTopDownWithMemo(int[] nums, Boolean[] memo, int i) {
        if (i >= nums.length) {
            return false;
        }

        if (i + nums[i] >= nums.length - 1) {
            memo[i] = true;
            return true;
        }

        if (memo[i] != null) {
            return memo[i];
        }

        boolean canJump = false;
        for (int j = 1; j <= nums[i]; j++) {
            canJump = canJump || canJumpTopDownWithMemo(nums, memo, i + j);
        }

        memo[i] = canJump;
        return canJump;
    }

    private boolean canJumpBottomUp(int[] nums, boolean[] dp) {
        int n = nums.length;
        dp[n - 1] = true;

        for (int i = n - 2; i >= 0; i--) {
            boolean canJump = false;

            if (i + nums[i] >= n - 1) {
                dp[i] = true;
                continue;
            }

            for (int j = i; j <= i + nums[i]; j++) {
                canJump = canJump || dp[j];
            }
            dp[i] = canJump;
        }

        return dp[0];
    }
}