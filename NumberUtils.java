import java.util.Scanner;

public class NumberUtils {

  
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }


    public static int sumNaturalNumbers(int n) {
        return (int) (n * (n + 1) / 2);
    }


    public static String toBinary(int n) {
        return Integer.toBinaryString(n);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

      
        if (isPrime(number)) {
            System.out.println(number + " is a prime number.");
        } else {
            System.out.println(number + " is NOT a prime number.");
        }

  
        int sum = sumNaturalNumbers(number);
        System.out.println("Sum of natural numbers up to " + number + " is: " + sum);

        String binary = toBinary(number);
        System.out.println("Binary value: " + binary);
        
        scanner.close();
    }
}
