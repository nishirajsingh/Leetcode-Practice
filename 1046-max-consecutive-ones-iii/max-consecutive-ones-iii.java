class Solution {
    public int longestOnes(int[] nums, int k) {
        int i=0,mx =0,c=0,s=0;
        int n = nums.length;
        for(int j=0;j<n;j++){
            if(nums[j]==1){
                c++;
            }else if(nums[j]==0 && s<=k){
                s++;
                c++;
            }
            while(s>k){
                if(nums[i]==0)s--;
                c--;
                i++;
            }
            mx = Math.max(mx,c);
        }
        return mx;
    }
}