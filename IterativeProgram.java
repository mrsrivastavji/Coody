import java.util.Scanner;

public class IterativeProgram {

    public static int getBigger(int a, int b) {
        return Math.max(a, b);
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int T = scanner.nextInt();
            for(int t = 0; t < T; t++) {
                int iterations = scanner.nextInt();
                int num1 = scanner.nextInt();
                int num2 = scanner.nextInt();
                for(int i = 0; i < iterations; i++) {
                    int bigger = getBigger(num1, num2);
                    int newVal = bigger / 2;
                    if(bigger == num1) {
                        num1 = newVal;
                    } else {
                        num2 = newVal;
                    }
                    System.out.println(newVal);
                    if(num1 < 2 || num2 < 2) break;
                }
            }
        }
    }
}