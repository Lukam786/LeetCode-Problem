class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int result[]=new int[nums.length-k+1];
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->{
            return b[0]-a[0];
        });
        for(int i=0; i<k; i++){
            pq.add(new int[]{nums[i],i});
        }
        result[0]=pq.peek()[0];
        for(int i=k; i<nums.length; i++){
            while(pq.size()>0 && pq.peek()[1]<=i-k){
                pq.remove();
            }
            pq.add(new int[]{nums[i],i});
            result[i-k+1]=pq.peek()[0];
        }
        return result;
    }
}