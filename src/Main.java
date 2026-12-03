import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        String fileLine;
        String[] inputArray = new String[2015]; // 21 for test file, 2015 for full input
        int indx = 0;
        int[] inputArrayInt = new int[2015]; // 21 for test file, 2015 for full input
        HashMap<Integer, Integer> counterTable = new HashMap<>();
        int idMult1 = 1;
        int idMult2 = 1;

        // read from file
        try (BufferedReader reader = new BufferedReader(new FileReader("input-1.txt")))
        {
            fileLine = reader.readLine();
            while (fileLine != null)
            {
                //System.out.println(fileLine);
                inputArray[indx] = fileLine;

                fileLine = reader.readLine();
                indx++;
            }
        }
        catch (IOException e)
        {
            System.out.println(e.getMessage());
        }

        // convert string values to int
        for (int i = 0; i < inputArray.length; i++) {
            // System.out.println(inputArray[i]);
            inputArrayInt[i] = Integer.parseInt(inputArray[i]);
        }

        // System.out.println("\n==============\n");

        // for (int j : inputArrayInt) {
        //    System.out.println(j);
        // }

        System.out.println("AOC2026 Day 1:");
        System.out.println("\n==============\n");

        // counting unique values
        for (int x : inputArrayInt) {
            counterTable.merge(x, 1, Integer::sum);
        }

        System.out.println("Unique values and number of entries:");
        System.out.println(counterTable);
        System.out.println("\n==============\n");

        System.out.println("Answer: " + idMult2);
        System.out.println("\n==============\n");
    }
}