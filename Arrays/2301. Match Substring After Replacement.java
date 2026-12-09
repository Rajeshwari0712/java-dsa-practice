// Leetcode : 2301 
// Don't overthink

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character,Set<Character>> map = new HashMap<>();
        for(int i=0;i<mappings.length;i++) {
            char ch = mappings[i][0];
            if(!map.containsKey(ch))
            map.put(ch,new HashSet<>());
            map.get(ch).add(mappings[i][1]);
        }
        int i=0,j=sub.length();
        while(j<=s.length()) {
            String s1 = s.substring(i,j);
            boolean flag = true;
            for(int k=0;k<sub.length();k++) {
                if(s1.charAt(k)!=sub.charAt(k)) {
                    if(!map.containsKey(sub.charAt(k))) {
                        flag = false;
                        break;
                    }
                    Set<Character> set = map.get(sub.charAt(k));
                    if(!set.contains(s1.charAt(k))) {
                        flag = false;
                        break;
                    }
                }            
            }
            if(flag)
            return true;
            i++;
            j++;
        }
        return false;
    }
}
