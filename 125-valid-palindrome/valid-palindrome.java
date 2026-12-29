class Solution {
    public boolean isP(String s,int i,int n){
        if(i>=n) return true;
        if(s.charAt(i)!=s.charAt(n-1)) return false;
        return isP(s,i+1,n-1);
    }
    public String remove(String s,StringBuilder sb,int i){
        if(i== s.length())return sb.toString();
        char c= s.charAt(i);
        if((c>='a' && c<='z') || (c>='0' && c<='9')) sb.append(c);
        return remove(s,sb,i+1);
    }

    public boolean isPalindrome(String s) {
        String newstr = remove(s.toLowerCase(),new StringBuilder(),0);
        return isP(newstr,0,newstr.length());
    }
}