class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int[] ans={-1,-1};
        for(int i=0;i<nums.length;i++)
        {
            int need=target-nums[i];
            if(map.containsKey(need))
            {
                ans[0]=i;
                ans[1]=map.get(need);
            }
            else{
                map.put(nums[i],i);
            }
        }
        return ans;
    }
}