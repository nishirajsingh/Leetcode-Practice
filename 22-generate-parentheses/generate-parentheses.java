class Solution {
    public void gp(int n,List<String> res,int o,int c,String temp){
        if(o==n && c==o){
            res.add(new String(temp));
            return;
        }
        if(o<n)gp(n,res,o+1,c,temp+"(");
        if(c<o)gp(n,res,o,c+1,temp+")");

    }
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        gp(n,res,0,0,"");
        return res;
    }
}