class Solution {
    public int[] twoSum(int[] numbers, int target) {
        HashMap<Integer,Integer>mpp=new HashMap<>();
        for(int i=0;i<numbers.length;i++)
        {
            int need=target-numbers[i];
            if(mpp.containsKey(need)){
                return new int[]{mpp.get(need)+1,i+1};
            }
            mpp.put(numbers[i],i);
        }
        return new int []{};
    }
}