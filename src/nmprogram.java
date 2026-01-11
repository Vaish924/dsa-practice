import java.util.Scanner;

public class nmprogram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.print("Enter m: ");
        int m = sc.nextInt();

        // Find closest multiples
        int q = n / m;
        int n1 = m * q;
        int n2 = m * (q + 1);

        // Compare distances
        if (Math.abs(n - n1) < Math.abs(n - n2)) {
            System.out.println("Output: " + n1);
        } else if (Math.abs(n - n1) > Math.abs(n - n2)) {
            System.out.println("Output: " + n2);
        } else {
            // If equal distance, print max absolute value
            System.out.println("Output: " + (Math.abs(n1) > Math.abs(n2) ? n1 : n2));
        }

        sc.close();
    }
}
