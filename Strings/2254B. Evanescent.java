import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while(t-- > 0) {
            int len = sc.nextInt();
            String s = sc.next();

            int n = 1;

            for(int i = 1; i < len; i++) {
                if(s.charAt(i) != s.charAt(i-1)) {
                    n++;
                }
            }

            int ans = n;

            for(int i = 1; i < len-1; i++) {

                if(s.charAt(i) != s.charAt(i-1) &&
                   s.charAt(i) != s.charAt(i+1)) {

                    int reduction = 1;

                    if(s.charAt(i-1) == s.charAt(i+1)) {
                        reduction = 2;
                    }

                    ans = Math.min(ans, n-reduction);
                }
            }

            System.out.println(ans);
        }
    }
}
