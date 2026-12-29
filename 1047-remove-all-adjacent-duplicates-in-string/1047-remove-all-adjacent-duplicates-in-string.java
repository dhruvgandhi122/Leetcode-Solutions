class Solution {
    public String removeDuplicates(String s) {
        StringBuilder sb =new StringBuilder(s);
        int n=s.length();
        for(int i=n-2;i>=0;i--){
            if (i + 1 < sb.length() && sb.charAt(i) == sb.charAt(i + 1)) {
                sb.delete(i, i + 2); // Deletes index i and i+1 together
            }
        }
        return sb.toString();
    }
}