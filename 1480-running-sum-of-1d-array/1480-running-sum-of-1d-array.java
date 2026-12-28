class Solution {
    public int[] runningSum(int[] nums) {
        int n=nums.length-1;
        int [] summ=new int[n+1];
        int sum=0;
        for(int i=0;i<=n;i++){
            sum+=nums[i];
            summ[i]=sum;
        }return summ;
    }
}