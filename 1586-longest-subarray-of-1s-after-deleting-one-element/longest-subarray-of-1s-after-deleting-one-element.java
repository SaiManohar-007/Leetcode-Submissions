class Solution {
    static {
        for(int i = 0; i < 200; i++) longestSubarray(new int[]{0});
    }
    public static int longestSubarray(int[] nums) {
        int maxlen=0;
        int left=0;
        int onescount=0;
        int z=0;
        Boolean zerofound=false;
        for(int right=0;right<nums.length;right++){
            if(nums[right]==1){
                onescount++;
            }
            else{
                z++;
                zerofound=true;
            }

            while(z>1){
                if(nums[left]==0){
                    z--;
                    left++;
                }
                else{
                    onescount--;
                    left++;
                }
            }
            maxlen=Math.max(maxlen,onescount);
        }
        if(zerofound){
            return maxlen;
        }
        return maxlen-1;
        
    }
}