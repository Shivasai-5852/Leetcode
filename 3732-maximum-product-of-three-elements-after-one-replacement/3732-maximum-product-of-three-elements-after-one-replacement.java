class Solution {
    public long maxProduct(int[] nums) {
        int first = -1;
        int second = -1;

        for (int i = 0; i < nums.length; i++) {
            if (first == -1 || Math.abs(nums[i]) > Math.abs(nums[first])) {
                second = first;
                first = i;
            }
            else if (second == -1 || Math.abs(nums[i]) > Math.abs(nums[second])) {
                second = i;
            }
        }
        long temp = Math.abs((long) nums[first]) * Math.abs((long) nums[second]);

        return temp * 100000L;
    }
}