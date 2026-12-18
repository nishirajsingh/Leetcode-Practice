class Solution {
    public int numberOfSubstrings(String s) {
        int[] freq = new int[]{0,0,0};
        int res=0;
        int i=0;
        for(int j=0;j<s.length();j++){
            freq[s.charAt(j)-'a']++;
            while(freq[0]>=1 && freq[1]>=1 && freq[2]>=1){
                res+=(s.length()-j);
                freq[s.charAt(i)-'a']--;
                i++;
            }
        }
        return res;
        
    }
}