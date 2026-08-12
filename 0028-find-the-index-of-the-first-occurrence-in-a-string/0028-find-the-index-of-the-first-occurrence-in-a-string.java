class Solution {
    public int strStr(String haystack, String needle) {
        int i=0;
        int j=i+needle.length();
        while(j<=haystack.length()){
            String substr=haystack.substring(i,j);
            if(substr.equals(needle)){
                return i;
            }
            i++;
            j++;
        }
        return -1;
    }
}