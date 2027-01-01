class Solution {

    private void helper(int idx,String s,String arr[],List<String> ans) {
        if(idx==3) {
            if(s.length()>=1 && s.length()<=3 && Integer.parseInt(s)<=255 && !(s.charAt(0)=='0' && s.length()>1)) {
            StringBuilder sb = new StringBuilder();
            for(int i=0;i<3;i++) {
                sb.append(arr[i]);
                sb.append('.');
            }
            sb.append(s);
            ans.add(sb.toString());
            }
            return;
        }
        int needMore = 4-(idx+1);
        for(int i=0;i<3 && i<s.length();i++) {
            String part = s.substring(0,i+1);
            if(part.charAt(0)=='0' && part.length()>1)
            break;
            if(Integer.parseInt(part)>255)
                continue;
            int rem = s.length()-(i+1);
            if(rem<needMore)
                break;
            if(rem>needMore*3)
                continue;
            arr[idx]=part;
            helper(idx+1,s.substring(i+1),arr,ans);
        }
    }

    public List<String> restoreIpAddresses(String s) {
        List<String> res = new ArrayList<>();
        String arr[] = new String[4];
        helper(0,s,arr,res);
        Collections.sort(res);
        return res;

    }
}
