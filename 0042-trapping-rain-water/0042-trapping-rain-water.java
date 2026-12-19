class Solution {
    public int trap(int[] height) {
        int left=0;
        int right=height.length-1;
        int totalWater=0;
        int leftMax=0,rightMax=0;
        while(left<=right){

            if(leftMax<rightMax){

                leftMax=Math.max(leftMax,height[left]);
                totalWater+=leftMax-height[left];
                left++;

            }
            else{

                rightMax=Math.max(rightMax,height[right]);
                totalWater+=rightMax-height[right];
                right--;
            }
        }

        return totalWater;
    }
}