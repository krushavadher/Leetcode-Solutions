class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();

        for(int i=0;i<s.length();i+=2){
             char ch=s.charAt(i);
            if(i==s.length()-1 && Character.isLetter(ch)){
                sb.append(ch);
                break;
            }
           
            char n=s.charAt(i+1);

            char next=(char)((int)ch+n-'0');
            sb.append(ch);
            sb.append(next);
        }
        return sb.toString();
    }
}