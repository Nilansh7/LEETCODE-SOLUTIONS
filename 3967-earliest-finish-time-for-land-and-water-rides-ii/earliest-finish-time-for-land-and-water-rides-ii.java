import java.util.*;

class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        int n = landStartTime.length;
        int m = waterStartTime.length;
        int minFinishLand = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            minFinishLand = Math.min(minFinishLand, landStartTime[i] + landDuration[i]);
        }
        
        int minFinishWater = Integer.MAX_VALUE;
        for (int j = 0; j < m; j++) {
            minFinishWater = Math.min(minFinishWater, waterStartTime[j] + waterDuration[j]);
        }

        int ans = Integer.MAX_VALUE;

        
        for (int j = 0; j < m; j++) {
            int currentFinish = Math.max(minFinishLand + waterDuration[j], waterStartTime[j] + waterDuration[j]);
            ans = Math.min(ans, currentFinish);
        }
        
        for (int i = 0; i < n; i++) {
            int currentFinish = Math.max(minFinishWater + landDuration[i], landStartTime[i] + landDuration[i]);
            ans = Math.min(ans, currentFinish);
        }

        return ans;
    }
}