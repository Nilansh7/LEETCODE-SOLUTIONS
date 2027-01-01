class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        int final1=0;
        int final2=0;
        int x = Integer.MAX_VALUE;
        for(int i=0;i<landStartTime.length;i++){
            for(int j=0;j<waterStartTime.length;j++){
                int landfinish=landStartTime[i]+landDuration[i];
                if(landfinish>=waterStartTime[j]){
                    final1 = landfinish+waterDuration[j];
                }else{
                    final1 = waterStartTime[j]+waterDuration[j];
                }

                int waterfinish=waterStartTime[j]+waterDuration[j];
                if(waterfinish>=landStartTime[i]){
                    final2=waterfinish+landDuration[i];
                }else{
                    final2 = landStartTime[i]+landDuration[i];
                }
                
                int ans = Math.min(final1,final2);
                if(x>ans){
                    x=ans;
                }
            }
        }return x;
    }
}