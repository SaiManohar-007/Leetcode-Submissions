class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)-> Integer.compare(a[0],b[0]));
        List<int []> result = new ArrayList<>();
        result.add(intervals[0]);
        for(int i=1;i<intervals.length;i++){
            int[] first=result.get(result.size()-1);
            int[] merged=intervals[i];
            if(first[1]>=merged[0]){
                // first[1]=merged[1];
                first[1]=Math.max(first[1],merged[1]);
                // result.set(result.size()-1,first);
            }
            else{
                result.add(intervals[i]);
            }
            
        }
        return result.toArray(new int[result.size()][]);
    }
}