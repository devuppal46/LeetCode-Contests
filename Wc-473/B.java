class Solution {
    public long maxAlternatingSum(int[] nums) {
        int n= nums.length;
        for (int i=0 ; i<n ; i++){
            if (nums[i]<0){
                nums[i]*= -1;
            }
        }
        Arrays.sort(nums);

        long score =0;
        int target =n/2;
        
        for (int i=0 ; i<n ; i++){
            if (target > 0){
                score -= nums[i]*nums[i];
                target --;
            }else{
                score += nums[i]*nums[i];
            }
            
        }
        return score;
        
    }
}