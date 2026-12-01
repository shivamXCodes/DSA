class Solution {
    public int[] runningSum(int[] nums) {
        if(nums.length==0 || nums.length==1){
            return nums;
        }
        int sum = nums[0];
        for(int i=1;i<nums.length;i++){
            nums[i]=nums[i-1]+nums[i];
        }
        return nums;
        
    }
}