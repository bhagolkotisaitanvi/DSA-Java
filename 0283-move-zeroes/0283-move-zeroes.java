class Solution {
    public void moveZeroes(int[] nums) {
        int n=nums.length;
        int pos=0;
        //pushing non-zero el to front
        for(int i=0;i<n;i++){
            if(nums[i]!=0){
                nums[pos]=nums[i];
                pos++;
            }
        }
        while(pos<n){
            nums[pos]=0;
            pos++;
        }
        for(int i=0;i<n;i++){
            System.out.print(nums[i]+" ");
        }
    }
}