import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int time = sc.nextInt();

        int arr[] = new int[n];
        for(int i=0;i<n;i++)
            arr[i]=sc.nextInt();
        int max = 0;
        int sum=0;
        int i=0,j=0;
        while(j<n) {
            sum+=arr[j];
            while(sum>time) {
                sum-=arr[i];
                i++;
            }
            max = Math.max(max,j-i+1);
            j++;
        }
        System.out.println(max);
    }
}
