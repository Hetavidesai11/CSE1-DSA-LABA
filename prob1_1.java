import java.util.*;
public class prob1_1 {
    public static void main(String[] args) {
        int n,h,k,i;
        String[] items = new String[100];
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of items");
        n = sc.nextInt();
        System.out.println("enter items");
        for(i=0;i<n;i++) {
            items[i]= sc.next();
        }
        System.out.println("Enter hours");
        h = sc.nextInt();
        k=h%n;
        System.out.println("Final list:");
        for(i=k;i<n;i++) {
            System.out.println(items[i]);
        }
        for( i=0;i<k;i++) {
            System.out.println(items[i]);
        }
    }
}