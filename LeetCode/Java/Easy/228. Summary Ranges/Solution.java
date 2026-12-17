
class Solution {
    public List<String> summaryRanges(int[] nums) {

        List<String> result = new ArrayList<>();

        int n = nums.length;
        int start = 0;

        for (int i = 1; i < n; i++) {

            if (nums[i] != nums[i - 1] + 1) {

                if (start == i - 1) {
                    result.add(String.valueOf(nums[start]));
                } else {
                    result.add(nums[start] + "->" + nums[i - 1]);
                }

                start = i;
            }
        }

        if (start == n - 1 && n > 0) {
            result.add(String.valueOf(nums[start]));
        } else if (n > 0) {
            result.add(nums[start] + "->" + nums[n - 1]);
        }

        return result;
    }
}
