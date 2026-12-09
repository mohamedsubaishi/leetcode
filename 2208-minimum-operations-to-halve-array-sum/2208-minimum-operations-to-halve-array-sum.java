class Solution {
    public int halveArray(int[] nums) {
        double  sum=0;
        PriorityQueue<Double>pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<nums.length;i++)
        {
            pq.add((double)nums[i]);
            sum+=nums[i];
        }
        Double halfsum=sum/2;
        int count=0;
        double cursum=0;
        while(cursum<halfsum)
        {
            Double ele=pq.poll();
            Double num=ele/2;
            cursum+=ele-num;
            pq.add(num);
            count++;
        }
        return count;
        

    }
}