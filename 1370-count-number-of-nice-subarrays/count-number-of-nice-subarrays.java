class Solution {
    public int subarraysum(int[] nums,int goal){
        if (goal<0) return 0;
        int i=0;
        int sum=0,res=0;
        int n = nums.length;
        for(int j=0;j<n;j++){
            if(nums[j]%2==1)sum++;
            while(sum>goal){
                if(nums[i]%2==1)sum--;
                i++;
            }
            if(sum<=goal)res+=(j-i+1);
        }
        return res;
    }
    public int numberOfSubarrays(int[] nums, int k) {
        return subarraysum(nums,k)-subarraysum(nums,k-1);
        
    }
}