class Solution {
    public void sortColors(int[] nums) {
       int ones = 0;
       int twos = 0;
       int zeros = 0;
       int fill = 0;
       for(int i = 0;i<nums.length;i++){
        if(nums[i] == 1){
            ones++;
        }else if(nums[i] == 2){
            twos++;
        } else if(nums[i] == 0){
            zeros++;
        }
       }
       fill = zeros;
       int j = 0;
       while(fill>0){
        nums[j] = 0;
        fill--;
        j++;
       }
       fill = ones;
       while(fill>0){
        nums[j] = 1;
        fill--;
        j++;
       }
       fill = twos;
       while(fill>0){
        nums[j] = 2;
        fill--;
        j++;
       }
       return;
    }
}