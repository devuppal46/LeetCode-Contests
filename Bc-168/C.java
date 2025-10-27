class Solution {
    public long minOperations(int[] nums1, int[] nums2) {
        int n = nums1.length;
        long minop = 0;
        boolean work = false;
        long potential = Integer.MAX_VALUE;

        for(int i=0 ; i<n ; i++){
            if (work==false && nums1[i] == nums2[n]){
                minop += 1;
                work = true;
            }
            
            //defininte
            if (work==false && nums2[n]>Math.min(nums1[i], nums2[i]) && nums2[n]<Math.max(nums1[i], nums2[i])){
                minop +=1;
                work =true;
            }
            minop += Math.abs(nums1[i]-nums2[i]);
                
            // potential
            long val = Math.min( 1+Math.abs(nums2[n]-nums1[i]) , 1+Math.abs(nums2[n]-nums2[i]));
            potential = Math.min(potential,val);
        }
        if (work == false){
            minop += potential;
        }
        return minop;
        
    }
}