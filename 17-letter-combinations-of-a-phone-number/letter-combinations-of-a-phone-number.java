class Solution {
    public void recursion(String d, int idx,String c ,int j,String[] arr,List<String> res){
        if(idx==d.length()) {
            res.add(c);
            return;
        }
        String temp = arr[d.charAt(idx)-'2'];
        if(j==temp.length())return;
        recursion(d,idx+1,c+temp.charAt(j),0,arr,res);
        recursion(d,idx,c,j+1,arr,res);
    }
    public List<String> letterCombinations(String digits) {
        String[] arr = {"abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        List<String> res = new ArrayList<>();
        recursion(digits,0,"",0,arr,res);
        return res;
    }
}