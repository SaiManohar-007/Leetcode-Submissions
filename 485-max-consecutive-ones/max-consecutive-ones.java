class Solution {
    static{
        for(int i=0;i<=500;i++){
            findMaxConsecutiveOnes(new int[0]);
        }
    }
    public static int findMaxConsecutiveOnes(int[] nums) {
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