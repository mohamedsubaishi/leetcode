class Solution {
    public int halveArray(int[] nums) {
        double sum=0;
        PriorityQueue<Double>pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<nums.length;i++)
        {
            pq.add((double)nums[i]);
            sum+=nums[i];
        }
        double halfsum=sum/2;
        double cursum=0;
        int count=0;
        while(cursum<halfsum)
        {
            double ele=pq.poll();
            double num=ele/2;
            pq.add(num);
            cursum+=ele-num;
            count++;
        }
        return count;
    }
}