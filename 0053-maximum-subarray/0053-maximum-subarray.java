class Solution {
    public int maxSubArray(int[] nums) {
        boolean check = false;
        for(int i=0; i<nums.length; i++){
            if(nums[i]>0){
                check = true;
                break;
            }
        }


        if(check == true){
            int currentSum = 0;
            int maxSum = Integer.MIN_VALUE;
            for(int i=0; i<nums.length; i++){
                currentSum += nums[i];

                if(currentSum < 0)
                    currentSum = 0;
                if(maxSum < currentSum)
                    maxSum = currentSum; 
            }
            return maxSum;
        }
        else{
            int smallestNegative  = Integer.MIN_VALUE;
            for(int i=0; i<nums.length; i++){
                if(nums[i]>smallestNegative)
                    smallestNegative = nums[i];
            }
            return smallestNegative;
        }
    }
}