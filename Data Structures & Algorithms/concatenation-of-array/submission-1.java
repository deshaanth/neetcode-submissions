class Solution {
    public int[] getConcatenation(int[] nums) {
        int []num=new int[2*nums.length];
        int j=0;
        while(j<nums.length){
            num[j]=nums[j];
            j++;
        }
        for(int i:nums){
            num[j++]=i;
        }
        return num;
    }
}