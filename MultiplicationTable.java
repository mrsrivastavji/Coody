public class MultiplicationTable {
    public static void main(String[] args) {
        System.out.println("Multiplication Table (1-5):");
        System.out.println("-------------------------");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(String.format("%-2d", i * j));
                if (j < 5) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}