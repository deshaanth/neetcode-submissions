class Solution {
    public int maxArea(int[] heights) {
        int left=0;
        int rigth=heights.length-1;
        int leftmax=0;
        int rigthmax=0;
        int l=0;
        int r=0;
        int a=0;
        while(left<rigth){
            if(leftmax<heights[left]){
                leftmax=heights[left];
                l=left; 
            }
            if(rigthmax<heights[rigth]){
                rigthmax=heights[rigth];
                r=rigth;  
            }
            if(leftmax<rigthmax){
                left++;
            }
            else{
                rigth--;
            }
            a=Math.max(a,(r-l)*Math.min(leftmax,rigthmax));
        }
        return a;
    }
}
