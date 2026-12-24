import java.util.Scanner;
public class day1_q2 {
	public static int factorial(int n) {
		if (n == 0) {
			return 0;
		}
		if (n == 1) {
			return 1;
		}
		return n * factorial(n - 1);
	}
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = scanner.nextInt();

        int result = factorial(n);
        System.out.println("Factorial: " + result);
        scanner.close();
    }
}
