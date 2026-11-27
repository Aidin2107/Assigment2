import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        int[] a = {4, 7, 9, 2, 5, 8, 1, 6};

        for (int i = 0; i < a.length; i++) {
            if (i % 2 == 0) {
                System.out.print(a[i] + " ");
            }
        }
    }
}