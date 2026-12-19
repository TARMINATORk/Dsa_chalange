class Solution {
    public int maxArea(int[] height) {
        int area=0;
        int width=0;
        int low=0;
        int high=height.length-1;
        while(low<=high){

            int h=Math.min(height[low],height[high]);
            width=high-low;
            int curr=h*width;
            area=Math.max(area,curr);

            if(height[low]<height[high]){
                low++;
            }
            else{
                high--;
            }
        }
        return area;
    }
}