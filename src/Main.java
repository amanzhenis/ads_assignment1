import java.util.Scanner;

public class Main {

    // 1)
    public static int sumOfSquares(int n) {
        if (n == 1) return 1;

        return n * n + sumOfSquares(n - 1);

        /*
        Time Complexity: O(n)
        Explanation: Function calls itself n times (from n to 1).

        Space Complexity: O(n)
        Explanation: Recursion stack stores n calls.
        */
    }

    // 2)
    public static int sumArray(int[] arr, int n) {
        if (n == 0) return 0;

        return arr[n - 1] + sumArray(arr, n - 1);

        /*
        Time Complexity: O(n)
        Explanation: Each element is processed once.

        Space Complexity: O(n)
        Explanation: n recursive calls in stack.
        */
    }

    // 3)
    public static int sumOfPowers(int b, int n) {
        if (n == 0) return 1;

        return power(b, n) + sumOfPowers(b, n - 1);

        /*
        Time Complexity: O(n^2)
        Explanation: power() takes O(n), and it's called n times.

        Space Complexity: O(n)
        */
    }

    public static int power(int b, int n) {
        if (n == 0) return 1;
        return b * power(b, n - 1);
    }

    // 4)
    public static void reversePrint(int n, Scanner sc) {
        if (n == 0) return;

        int x = sc.nextInt();
        reversePrint(n - 1, sc);
        System.out.print(x + " ");

        /*
        Time Complexity: O(n)
        Explanation: Reads and prints n elements once.

        Space Complexity: O(n)
        Explanation: Recursion depth is n.
        */
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1)
        int n1 = sc.nextInt();
        System.out.println(sumOfSquares(n1));

        // 2)
        int n2 = sc.nextInt();
        int[] arr = new int[n2];
        for (int i = 0; i < n2; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(sumArray(arr, n2));

        // 3)
        int b = sc.nextInt();
        int n3 = sc.nextInt();
        System.out.println(sumOfPowers(b, n3));

        // 4)
        int n4 = sc.nextInt();
        reversePrint(n4, sc);

        sc.close();
    }
}