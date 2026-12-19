class Solution {
    public boolean isPrefixString(String s, String[] words) {
        boolean flag = false;
        StringBuilder sb = new StringBuilder();
        int i=0;
        while(i<words.length && s.length()>sb.length()) {
            sb.append(words[i]);
            i++;
        }
        if(s.length()!=sb.length())
        return false;
        String s2 = sb.toString();
        if(!s2.equals(s))
        return false;
        return true;
    }
}
