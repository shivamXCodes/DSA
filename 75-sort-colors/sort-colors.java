class Solution {
    public void sortColors(int[] nums) {
        
    
        int num0=0;
        int num1=0;
        int num2=0;

        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                num0++;
            }if(nums[i]==1){
                num1++;
            }if(nums[i]==2){
                num2++;
            }
        }
        int i=0;
        while(i<nums.length){
            if(num0!=0){
                nums[i]=0;
                --num0;
            }else if(num1!=0){
                nums[i]=1;
                --num1;
            }else if(num2!=0){
                nums[i]=2;
                --num2;
            }
            i++;
        }
    }
}
