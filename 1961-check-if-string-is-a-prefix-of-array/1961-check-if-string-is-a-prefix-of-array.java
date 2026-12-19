class Solution {
    public boolean isPrefixString(String s, String[] words) {
      StringBuilder sb=new StringBuilder();
        for(int i=0;i<words.length;i++){
            if(sb.length()>=s.length()){
                break;
            }
            sb.append(words[i]);
        }
        return sb.toString().equals(s);
    }
}