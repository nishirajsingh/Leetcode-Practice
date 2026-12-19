class Solution {
    public int subarraysum(int[] nums,int goal){
        if (goal<0) return 0;
        Map<Integer,Integer> map = new HashMap<>();
        int i=0;
        int sum=0,res=0;
        int n = nums.length;
        for(int j=0;j<n;j++){
            map.put(nums[j],map.getOrDefault(nums[j],0)+1);
            while(map.size()>goal){
                map.put(nums[i],map.get(nums[i])-1);
                if(map.get(nums[i]) == 0){
                    map.remove(nums[i]);
                }
                i++;
            }
            res+=(j-i+1);
        }
        return res;
    }
    public int subarraysWithKDistinct(int[] nums, int k) {
        return subarraysum(nums,k)-subarraysum(nums,k-1);
    }
}