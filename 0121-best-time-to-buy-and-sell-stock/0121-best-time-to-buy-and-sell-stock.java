class Solution {
    public int maxProfit(int[] prices) {
        int cheapday=Integer.MAX_VALUE;
        int maxprof=0;
        for(int i=0;i<prices.length;i++)
        {
            if(cheapday>prices[i])
            {
                cheapday=prices[i];
            }
            else{
                int profit=prices[i]-cheapday;
                maxprof=Math.max(profit,maxprof);
            }
        }
        return maxprof;
    }
}