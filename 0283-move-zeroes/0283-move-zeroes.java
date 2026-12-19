class Solution {
    public void moveZeroes(int[] nums) {
        int k=0;
        int c=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                c++;
            }
            else{
                nums[k]=nums[i];
                k++;
            }
        }
        for(int i=nums.length-c;i<nums.length;i++){
            nums[i]=0;
        }
    }
}