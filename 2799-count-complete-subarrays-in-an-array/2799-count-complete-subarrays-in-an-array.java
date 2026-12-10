class Solution {
    public int countCompleteSubarrays(int[] nums) {
        HashSet<Integer>set=new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        int temp=set.size();
        int left=0,count=0;
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int right=0;right<nums.length;right++){
            hm.put(nums[right],hm.getOrDefault(nums[right],0)+1);
            while(hm.size()==temp){
                count+=nums.length-right;
                hm.put(nums[left],hm.get(nums[left])-1);
                if(hm.get(nums[left])==0){
                    hm.remove(nums[left]);
                }
                 left++;
            }
        }
        return count;
        
    }
}