class Solution {
    public int trap(int[] height) {
        if(height.length <=2)
            return 0;
        
        int LMaxBoundary[] = new int[height.length];
        LMaxBoundary[0] = height[0];
        for(int i=1; i<LMaxBoundary.length; i++){
            if(LMaxBoundary[i-1]>=height[i]){
                LMaxBoundary[i] = LMaxBoundary[i-1];
            }
            else{
                LMaxBoundary[i] = height[i];
            }
        }

        int RMaxBoundary[] = new int[height.length];
        RMaxBoundary[height.length - 1] = height[height.length - 1];
        for(int i=RMaxBoundary.length-2; i>=0; i--){
            if(RMaxBoundary[i+1]>=height[i]){
                RMaxBoundary[i] = RMaxBoundary[i+1];
            }
            else{
                RMaxBoundary[i] = height[i];
            }
        }

        int TotalTrappedWater = 0;
        for(int i=0; i<height.length; i++){
            int waterlevel = Math.min(LMaxBoundary[i], RMaxBoundary[i]);
            int trappedwater = waterlevel - height[i];
            if(trappedwater<0){
                trappedwater = 0;
            }
            TotalTrappedWater += trappedwater;
        }

        return TotalTrappedWater;
    }
}