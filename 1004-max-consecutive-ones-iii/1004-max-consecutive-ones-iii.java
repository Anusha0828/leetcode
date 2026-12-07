class Solution {
    public int longestOnes(int[] nums, int k) {
        // int left=0,maxlength=0;
        // for(int right=0;right<nums.length;right++){
        //    if(nums[right]==0){
        //     k--;
        //    }
        //    while(k<0){
        //     if(nums[left]==0){
        //         k++;
        //     }
        //     left++;
        //    }
        //    maxlength=Math.max(maxlength,right-left+1);
        // }
        // return maxlength;
        int left=0,maxLength=0,count=0;
        for(int right=0;right<nums.length;right++){
            if(nums[right]==0){
                count++;
            }
            while(count>k){
                if(nums[left]==0){
                    count--;
                }
                    left++;
            }
            maxLength=Math.max(maxLength,right-left+1);
        }
        return maxLength;
        
    }
}