class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxlen=0;
        int len=0;
        for(int num:nums){
            if(num==1){
                len++;
            }
            else{
                len=0;
            }
            maxlen=Math.max(maxlen,len);
        }
        return maxlen;
    }
}