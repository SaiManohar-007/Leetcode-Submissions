class Solution {
    public int longestOnes(int[] nums, int k) {
        int onescount=0;
        int zeroescount=0;
        int maxlen=0;
        int kcount=0;
        int left=0;
        for(int right=0;right<nums.length;right++){
            if(nums[right]==1){
                onescount++;
            }
            else{
                zeroescount++;
            }
            
            while(zeroescount>k){
                if(nums[left]==0){
                    zeroescount--;
                    left++;
                }
                else{
                    onescount--;
                    left++;
                }
            }
           
            maxlen=Math.max(maxlen,onescount+zeroescount);
        }
        return maxlen;
    }
}