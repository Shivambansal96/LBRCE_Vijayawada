
import java.util.ArrayList;

public class Day9 {
    public static void main(String[] args) {
        // // ================ Train Departure ==================== //

        // int n = 4;
        // int[] arrivals = { 900, 940, 950, 1100, 1500, 910, 1800 };
        // int[] departures = { 910, 1200, 1120, 1130, 1900, 1800, 2000 };

        // int arrivalPointer = 1;
        // int departurePointer = 0;

        // int platforms = 1;
        // int maxPlatforms = 1;

        // while (arrivalPointer < n && departurePointer < n) {

        // if (arrivals[arrivalPointer] < departures[departurePointer]) {
        // platforms++;
        // arrivalPointer++;
        // }

        // else {
        // platforms--;
        // departurePointer++;
        // }

        // maxPlatforms = Math.max(platforms, maxPlatforms);

        // }

        // System.out.println("Min Platforms required = " + maxPlatforms);

        // // ================ Train Departure ==================== //
        // // ================ Product Of Array Except ==================== //

        int[] arr = { 1, 2, 5, 4, 10 };

        int totalProd = 1;

        int count = 0;

        for (int val : arr) {
            if (val == 0)
                count++;
            else
                totalProd *= val;
        }

        // int[] res = new int[arr.length];
        ArrayList<Integer> res = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            if (count > 1)
                res.add(0);

            else if (count == 1) {
                if (arr[i] == 0)
                    res.add(totalProd);
                else
                    res.add(0);
            }

            else
                res.add(totalProd / arr[i]);
        }

        System.out.println(res);

        // // ================ Product Of Array Except ==================== //

    }
}
