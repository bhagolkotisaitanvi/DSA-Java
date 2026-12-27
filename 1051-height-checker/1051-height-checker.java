class Solution {
    public int heightChecker(int[] heights) {
        int n=heights.length;
        int count=0;
        int [] expected=new int[n];
        for(int i=0;i<n;i++){
            expected[i]=heights[i];
        }
        for(int i=0;i<n;i++){
            int min=i;
            for(int j=i+1;j<n;j++){
                if(heights[j]<heights[min]){
                    min=j;
                }
            }
            int temp=heights[i];
            heights[i]=heights[min];
            heights[min]=temp;
        }
        
        for(int i=0;i<n;i++){
            if(heights[i]!=expected[i]){
                count++;
            }
        }return count;
    }
}