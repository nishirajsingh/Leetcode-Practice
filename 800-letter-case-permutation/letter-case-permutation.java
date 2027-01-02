class Solution {
    public boolean isA(char c){
        c = Character.toLowerCase(c);
        return (c>='a' && c<='z');
    }
    public void lcp(String s, List<String>res,int i,String temp){
        if(i==s.length()){
            res.add(temp);
            return;
        }
        if(isA(s.charAt(i))){
            char c = s.charAt(i);
            if(c==Character.toLowerCase(c))c=Character.toUpperCase(c);
            else c=Character.toLowerCase(c);
            lcp(s,res,i+1,temp+c);
        }
        lcp(s,res,i+1,temp+s.charAt(i));


    }
    public List<String> letterCasePermutation(String s) {
        List<String> res = new ArrayList<>();
        lcp(s,res,0,"");
        return res;
        
    }
}