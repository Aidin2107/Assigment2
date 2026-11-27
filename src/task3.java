import java.util.Scanner;
public class task3 {
    public static void main(String[] args) {
        Scanner Scan = new Scanner(System.in);
        Scanner sc = new Scanner(System.in);
        int[] a = new int[8];
        int count = 0;

        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < a.length; i++) {
            if (a[i] >= 10 && a[i] <= 20) {
                count++;
            }
        }
        System.out.println("Count"+ count);
    }
}
