
class Solution {
    public boolean circularArrayLoop(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) continue;

            int slow = i;
            int fast = i;
            boolean direction = nums[i] > 0;

            while (true) {
                slow = next(nums, slow, direction);
                if (slow == -1) break;

                fast = next(nums, fast, direction);
                if (fast == -1) break;

                fast = next(nums, fast, direction);
                if (fast == -1) break;

                if (slow == fast) return true;
            }
        }

        return false;
    }

    private int next(int[] nums, int i, boolean direction) {
        boolean currentDirection = nums[i] > 0;

        if (currentDirection != direction) return -1;

        int next = ((i + nums[i]) % nums.length + nums.length)
                   % nums.length;

        if (next == i) return -1;

        return next;
    }
}
