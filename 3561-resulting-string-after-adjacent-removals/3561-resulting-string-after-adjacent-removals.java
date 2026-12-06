class Solution {
    public String resultingString(String s) {
        

        StringBuilder sb=new StringBuilder();

        for(char ch:s.toCharArray()){
            int len=sb.length();

            if(len>0 && (Math.abs(sb.charAt(len-1)-ch)==1 || (ch=='z' && sb.charAt(len-1)=='a')  || (ch=='a' && sb.charAt(len-1)=='z'))){
                sb.deleteCharAt(len-1);
            }
            else{
                sb.append(ch);
            }
        }

        String ans=sb.toString();
        return ans;
    }
}