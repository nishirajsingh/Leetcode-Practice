class Solution {
    public void cs(int[]nums,int k,int i,int sum,List<Integer> temp,List<List<Integer>> res){
        if(sum==k){
                res.add(new ArrayList<>(temp));
                return;
            }
        if(i==nums.length){
            // if(sum==k){
            //     res.add(new ArrayList<>(temp));
            // }
            return;
        }
        if(sum+nums[i]<=k){
            temp.add(nums[i]);
            cs(nums,k,i,sum+nums[i],temp,res);
            temp.remove(temp.size()-1);
        }
        cs(nums,k,i+1,sum,temp,res);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        cs(candidates,target,0,0,new ArrayList<>(),res);
        return res;
        
    }
}