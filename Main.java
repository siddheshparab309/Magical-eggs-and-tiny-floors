public class Main {

    public static void main(String[] args) {

        System.out.printf("%-10s %-20s %-15s\n", "n", "Optimal_First_Drop", "time_microseconds");
        System.out.println("--------------------------------------------------");

        int m = 2;
        int[] n_values = {
                1000, 5000, 10000, 15000, 20000, 25000,
                30000, 35000, 40000, 45000, 55000, 65000,
                75000, 85000, 95000, 105000, 115000, 125000
        };
        long totalStartTime = System.nanoTime();

        for (int n : n_values) {
            long startTime = System.nanoTime();
            int result = EggDropSolver.findOptimalFirstDrop(m, n);
            long endTime = System.nanoTime();
            long duration = (endTime - startTime) / 1000;
            System.out.printf("%-10d %-20d %-15d\n", n, result, duration);
        }
        long totalEndTime = System.nanoTime();
        double totalDurationSeconds = (totalEndTime - totalStartTime) / 1_000_000_000.0;
        System.out.println("--------------------------------------------------");
        System.out.printf("\nTotal execution time: %.2f seconds\n", totalDurationSeconds);
    }

}