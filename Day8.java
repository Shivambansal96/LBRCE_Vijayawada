import java.util.HashMap;

public class Day8 {
    public static void main(String[] args) {
        // int[] arr = {1, 5, 7, -1, 5};
        // int target = 6;
        // int[] arr = { 5, 5, 5, 5 };
        // int target = 10;
        // boolean flag = false;

        // int count = 0;
        // for (int i = 0; i < arr.length; i++) {
        // for (int j = i + 1; j < arr.length; j++) {
        // if (arr[i] + arr[j] == target) {
        // count++;
        // flag = true;
        // }
        // }
        // }
        // if (flag)
        // System.out.println(count);
        // else
        // System.out.println("Target not Found");

        // ================== Optimized (Using HashMap)  ========================= //

        // int[] arr = { 5, 5, 5, 5 };
        // int target = 10;
        int[] arr = { 1, 5, 7, -1, 5 };
        int target = 6;
        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            int diff = target - arr[i];
            if (map.containsKey(diff)) {
                count += map.get(diff);
            }
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        System.out.println(count);

    }

}
