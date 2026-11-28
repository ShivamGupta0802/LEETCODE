class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int maxrn = 0;
      for(int i = 0; i<nums.length;i++){
        if(nums[i] == 1){
            maxrn++;
        }
        else if(nums[i] == 0){
            maxrn = 0;
        }
        if(max<maxrn){
            max = maxrn;
        }
      }
      return max;  
    }
}