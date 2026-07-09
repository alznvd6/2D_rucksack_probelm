import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        int[] inputSizes = {5, 10, 20, 30, 40, 50, 70, 100};
        int instancesPerSize = 3;

        File reportDir = new File("report");
        if (!reportDir.exists()) {
            boolean created = reportDir.mkdir();
//            if (!created) {
//                System.err.println("Failed to create 'report' directory.");
//            }
        }

        String csvFilePath = "report/results.csv";
        try (FileWriter csvWriter = new FileWriter(csvFilePath, false)) {
            csvWriter.write("Size,DP,BT,BNB,Greedy\n");
        } catch (Exception e) {
            System.err.println("Error CSV file: " + e.getMessage());
        }

        System.out.println("==============================================================================");
        System.out.println("   Size   |   DP (ms)   |   BT (ms)   |   B&B (ms)   |   Greedy (ms) |");
        System.out.println("==============================================================================");

        for (int sizeIdx = 0; sizeIdx < inputSizes.length; sizeIdx++) {
            int n = inputSizes[sizeIdx];

            double sumDP = 0, sumBT = 0, sumBNB = 0, sumGreedy = 0;
            int countDP = 0, countBT = 0, countBNB = 0, countGreedy = 0;

            for (int inst = 0; inst < instancesPerSize; inst++) {
                String fileName = String.format("test_data/input_%d_inst%d.txt", n, inst);
                File file = new File(fileName);

                if (!file.exists()) {
                    System.err.println("Missing test file: " + fileName + ". You might run DataGenerator first!");
                    continue;
                }

                try (Scanner scanner = new Scanner(file)) {
                    int numItems = scanner.nextInt();
                    int maxW = scanner.nextInt();
                    int maxV = scanner.nextInt();

                    Item[] items = new Item[numItems];
                    for (int i = 0; i < numItems; i++) {
                        int profit = scanner.nextInt();
                        int weight = scanner.nextInt();
                        int volume = scanner.nextInt();
                        items[i] = new Item(i, profit, weight, volume);
                    }

                    // ---  Dynamic Programming ---
                    if (n <= 50) {
                        DPSolver dpSolver = new DPSolver();
                        long start = System.nanoTime();
                        dpSolver.solve(items.clone(), maxW, maxV);
                        long end = System.nanoTime();
                        sumDP += (end - start) / 1e6;
                        countDP++;
                    }

                    // ---  Backtracking ---
                    if (n <= 30) {
                        BacktrackingSolver btSolver = new BacktrackingSolver();
                        long start = System.nanoTime();
                        btSolver.solve(items.clone(), maxW, maxV);
                        long end = System.nanoTime();
                        sumBT += (end - start) / 1e6;
                        countBT++;
                    }

                    // ---  Branch and Bound ---
                    if (n <= 60) {
                        SimpleBranchAndBound bnbSolver = new SimpleBranchAndBound();
                        long start = System.nanoTime();
                        bnbSolver.solve(items.clone(), maxW, maxV);
                        long end = System.nanoTime();
                        sumBNB += (end - start) / 1e6;
                        countBNB++;
                    }

                    // ---  Greedy ---
                    {
                        GreedySolver greedySolver = new GreedySolver();
                        long start = System.nanoTime();
                        greedySolver.solve(items.clone(), maxW, maxV);
                        long end = System.nanoTime();
                        sumGreedy += (end - start) / 1e6;
                        countGreedy++;
                    }

                } catch (Exception e) {
                    System.err.println("Error reading " + fileName + ": " + e.getMessage());
                }
            }

            double avgDP = countDP > 0 ? sumDP / countDP : -1;
            double avgBT = countBT > 0 ? sumBT / countBT : -1;
            double avgBNB = countBNB > 0 ? sumBNB / countBNB : -1;
            double avgGreedy = countGreedy > 0 ? sumGreedy / countGreedy : 0;

            System.out.printf("   %3d     |   %8s   |   %8s   |   %8s   |   %8.3f   |\n", n,
                    avgDP >= 0 ? String.format("%.3f", avgDP) : "  ---   ",
                    avgBT >= 0 ? String.format("%.3f", avgBT) : "  ---   ",
                    avgBNB >= 0 ? String.format("%.3f", avgBNB) : "  ---   ",
                    avgGreedy);

            try (FileWriter csvWriter = new FileWriter(csvFilePath, true)) {
                csvWriter.write(String.format("%d,%.3f,%.3f,%.3f,%.3f\n", n, avgDP, avgBT, avgBNB, avgGreedy));
            } catch (Exception e) {
                System.err.println("Error saving results to CSV for size " + n + ": " + e.getMessage());
            }
        }

        System.out.println("==============================================================================");
    }
}