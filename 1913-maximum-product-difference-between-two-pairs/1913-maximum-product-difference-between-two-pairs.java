class Solution {
    public int maxProductDifference(int[] nums) {
      Arrays.sort(nums);
      int diff = Math.abs((nums[0]*nums[1])-(nums[nums.length-1]*nums[nums.length-2]));
      return diff;
    }
}