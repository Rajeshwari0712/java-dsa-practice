import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

            long n = sc.nextInt();
            int m = sc.nextInt();
            Set<Integer> rows = new HashSet<>();
            Set<Integer> cols = new HashSet<>();
            for(int i=0;i<m;i++) {
                int x = sc.nextInt();
                int y = sc.nextInt();
                rows.add(x);
                cols.add(y);
                long occ = (long)(rows.size()*n)+(long)(cols.size()*(n-rows.size()));
                System.out.print(n*n-occ+" ");
        }
    }
}
