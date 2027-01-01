class Solution {
    public void ss(int[] nums,int i,List<Integer> temp,List<List<Integer>>res){
        if(i==nums.length){
            res.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[i]);
        ss(nums,i+1,temp,res);
        temp.remove(temp.size()-1);
        ss(nums,i+1,temp,res);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        ss(nums,0,temp,res);
        return res;
    }
}