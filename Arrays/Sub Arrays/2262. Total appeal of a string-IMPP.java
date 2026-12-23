/*
here we are trying to calculate for how many times a character in the string contributes for appeal 
we do this by checking how many start and end points it has so we multiply them to get all combinations.
if we encounter the same character again we take the start points ryt after the previous smae character 
to ignore the repeated contribution counting which will result in wrong ans.
*/
  

class Solution {
    public long appealSum(String s) {
        int lastOcc[] = new int[26];
        Arrays.fill(lastOcc,-1);
        long ans = 0;
        for(int i=0;i<s.length();i++) {
            char ch = s.charAt(i);
            long start = i-lastOcc[ch-'a'];
            long end = s.length()-i;
            ans+= start*end;
            lastOcc[ch-'a']=i;
        }
        return ans;
    }
}
