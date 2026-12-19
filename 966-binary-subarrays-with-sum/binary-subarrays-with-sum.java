class Solution {
    public int subarraysum(int[] nums,int goal){
        if (goal<0) return 0;
        int i=0;
        int sum=0,res=0;
        int n = nums.length;
        for(int j=0;j<n;j++){
            sum+=nums[j];
            while(sum>goal){
                sum-=nums[i];
                i++;
            }
            if(sum<=goal)res+=(j-i+1);
        }
        return res;
    }
    public int numSubarraysWithSum(int[] nums, int goal) {
        return subarraysum(nums,goal)-subarraysum(nums,goal-1);
    }
}