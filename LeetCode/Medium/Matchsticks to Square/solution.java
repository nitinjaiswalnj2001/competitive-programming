class Solution {
    public boolean makesquare(int[] matchsticks) {
        int sum = 0;

        for (int num : matchsticks) {
            sum += num;
        }

        if (sum % 4 != 0) return false;

        int target = sum / 4;

        Arrays.sort(matchsticks);

        if (matchsticks[matchsticks.length - 1] > target)
            return false;

        int[] sides = new int[4];

        return solve(matchsticks, matchsticks.length - 1,
                     sides, target);
    }

    boolean solve(int[] nums, int index,
                  int[] sides, int target) {

        if (index < 0) return true;

        for (int i = 0; i < 4; i++) {

            if (sides[i] + nums[index] > target)
                continue;

            sides[i] += nums[index];

            if (solve(nums, index - 1, sides, target))
                return true;

            sides[i] -= nums[index];

            if (sides[i] == 0) break;
        }

        return false;
    }
}