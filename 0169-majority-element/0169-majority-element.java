class Solution {
    public int majorityElement(int[] nums) {
        int max=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(count==0){
                count=1;
                max=nums[i];
            }
            else if(nums[i]==max){
                count++;
            }
            else{
                count--;
            }
        }return max;
    }
}