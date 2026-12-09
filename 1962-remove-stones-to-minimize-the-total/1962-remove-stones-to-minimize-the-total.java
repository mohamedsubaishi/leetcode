class Solution {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer>maxheap=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<piles.length;i++)
        {
            maxheap.add(piles[i]);
        }
        while(k>0)
        {
            int ele=maxheap.peek();
            int newel=(ele+1)/2;
            maxheap.remove(ele);
            maxheap.add(newel);
            k--;
        }
        int sum=0;
        while(!maxheap.isEmpty())
        {
            sum+=maxheap.poll();
        }
        return sum;
    }
}