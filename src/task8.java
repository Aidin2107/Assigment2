public class task8 {
    public static void main(String[] args) {
        int[] a = {18, 20, 22, 19, 21, 24, 16};

        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
        }
        double average = (double) sum / a.length;

        int count = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] > average) {
                count++;
            }
        }

        System.out.println("Average: " + average + "; above: " + count);
    }
}
