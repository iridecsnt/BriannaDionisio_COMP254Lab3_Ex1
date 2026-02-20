import java.util.Scanner;

public class BriannaDionisio_COMP254Lab3_Ex1 {

    // method to multiply m and n using only addition
    public static int product(int m, int n) {
        // base case: if we are down to 1, just return m
        if (n == 1) {
            return m;
        }
        // recursive step: keep adding m to itself n times
        return m + product(m, n - 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter first number (m): ");
        int m = input.nextInt();
        
        System.out.print("Enter second number (n): ");
        int n = input.nextInt();
        
        System.out.println("Result: " + product(m, n));
        
        input.close();
    }
}