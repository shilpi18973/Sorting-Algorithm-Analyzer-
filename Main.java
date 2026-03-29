import java.util.*;
import java.io.*;

public class Main {

    public static int[] generateArray(int size) {
        Random rand = new Random();
        int[] arr = new int[size];

        for(int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(10000);
        }
        return arr;
    }

    public static void main(String[] args) throws IOException {

        int[] sizes = {100, 500, 1000, 5000};
        String[] algorithms = {"Bubble", "Insertion", "Merge"};

        FileWriter writer = new FileWriter("data/results.csv");
        writer.write("Algorithm,Size,Time\n");

        for(String algo : algorithms) {
            for(int size : sizes) {
                int[] arr = generateArray(size);

                long time = PerformanceAnalyzer.measureTime(algo, arr);

                System.out.println(algo + " | Size: " + size + " -> " + time + " ms");

                writer.write(algo + "," + size + "," + time + "\n");
            }
        }

        writer.close();
        System.out.println("Results saved!");
    }
}