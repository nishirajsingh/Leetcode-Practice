class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public void isP(int[] nums, List<Integer> temp,int i){
        if(temp.size()==nums.length){
            res.add(temp);
            return; 
        }
        if(i==nums.length)return;
        if(!temp.contains(nums[i])){
            List<Integer> tempnext = new ArrayList<>(temp);
            tempnext.add(nums[i]);
            isP(nums,tempnext,0);
        }
        isP(nums,temp,i+1);
    }
    public List<List<Integer>> permute(int[] nums) {
        List<Integer> temp = new ArrayList<>();
        isP(nums,temp,0);
        return res;
        
    }
}