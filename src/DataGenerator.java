import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class DataGenerator {
    public static void main(String[] args) {
        int[] inputSizes = {5, 10, 20, 30, 40, 50, 70, 100};
        int instancesPerSize = 3;
        Random rand = new Random(); // you can set seed to 42 for repeatable test

        File dir = new File("test_data");
//        if (!dir.exists()) {
//            dir.mkdir();
//        }

        for (int n : inputSizes) {
            for (int inst = 0; inst < instancesPerSize; inst++) {
                String fileName = String.format("test_data/input_%d_inst%d.txt", n, inst);
                try (FileWriter writer = new FileWriter(fileName)) {

                    int[] profits = new int[n];
                    int[] weights = new int[n];
                    int[] volumes = new int[n];
                    int totalWeight = 0, totalVolume = 0;

                    for (int i = 0; i < n; i++) {
                        profits[i] = 10 + rand.nextInt(100);
                        weights[i] = 1 + rand.nextInt(30);
                        volumes[i] = 1 + rand.nextInt(25);
                        totalWeight += weights[i];
                        totalVolume += volumes[i];
                    }

                    int maxW = totalWeight / 2;
                    int maxV = totalVolume / 2;


                    writer.write(n + " " + maxW + " " + maxV + "\n");

                    for (int i = 0; i < n; i++) {
                        writer.write(String.format("%d %d %d\n", profits[i], weights[i], volumes[i]));
                    }

                    System.out.println("Created Test: " + fileName);
                } catch (IOException e) {
                    System.err.println("Error: " + e.getMessage());
                }
            }
        }
        System.out.println("All test data generated successfully inside 'test_data/' directory!");
    }
}