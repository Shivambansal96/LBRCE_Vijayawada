
public class Day6 {

    public static void printNto1(int n) {
        if(n == 0)
            return;

        System.out.println("INSIDE FN BEfore " + n);
        printNto1(n-1);
        System.out.println("INSIDE FN After " + n);
    
    }
    public static void main(String[] args) {
        int n = 5;
        System.out.println("Code Ends");
        System.out.println("Outside Fn " + n);
        
        printNto1(n);
        System.out.println("Code Starts");



        // // ============ Compress Consecutive String Characters ===================== //

        // String s = "aaabbccccdaa";
        // int count = 1;
        // // String newStr = "";
        // StringBuilder newStr = new StringBuilder();
        // for (int i = 0; i < s.length(); i++) {
        //     if ((i < s.length() - 1) && (s.charAt(i) == s.charAt(i + 1))) {
        //         count++;
        //     } else {
        //         if (count > 1) {
        //             newStr.append(s.charAt(i));
        //             newStr.append(count);
        //             // newStr = newStr + s.charAt(i);
        //             // newStr = newStr + count;
        //         } else {
        //             newStr.append(s.charAt(i));
        //             // newStr = newStr + s.charAt(i);
        //         }
        //         count = 1;
        //     }
        // }
        // System.out.println(newStr);
        // // ============ Compress Consecutive String Characters ===================== //
        // // ============ Count Frequency ===================== //
        // int[] arr = {43, 43, 65, 12, 998, 99};
        // TreeMap<Integer, Integer> map = new TreeMap<>();
        // for(int i= 0; i < arr.length; i++) {
        //     if(map.containsKey(arr[i])) {
        //         map.put(arr[i], map.get(arr[i]) + 1);
        //     }
        //     else {
        //         map.put(arr[i], 1);
        //     }
        // }
        // System.out.println(map);
        // // ============ Count Frequency ===================== //
        // // ============ First Unique Character ===================== //
        // String s = "leetcode";
        // LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();
        // for (int i = 0; i < s.length(); i++) {
        //     if (map.containsKey(s.charAt(i))) {
        //         map.put(s.charAt(i), map.get(s.charAt(i)) + 1);
        //     } else {
        //         map.put(s.charAt(i), 1);
        //     }
        // }
        // // System.out.println(map);
        // int res = -1;
        // for(Map.Entry<Character, Integer> e : map.entrySet()) {
        //     if(e.getValue() == 1) {
        //         res = s.indexOf(e.getKey());
        //         break;
        //     }
        // }
        // System.out.println(res);
        // // ============ First Unique Character ===================== //
        // // ============ Missing Number ===================== //
        // int n = 5;
        // int[] arr = {1, 2, 4, 5};
        // int sumTotal = 0;
        // for (int i = 1; i <= n; i++)
        //     sumTotal += i;
        // int arrTotal = 0;
        // for (int val : arr)
        //     arrTotal += val;
        // int res = sumTotal - arrTotal;
        // System.out.println("Missing Number = " + res);
        // // ============ Missing Number ===================== //
        // // ============ Max Sum of SubArray ===================== //
        // int[] arr = {1, 2, 3, -2, 5, -1};
        // int[] arr = {-2, 1, -3, 4, 5};
        // int maxSum = arr[0];
        // int currentSum = 0;
        // for (int i = 0; i < arr.length; i++) {
        //     currentSum += arr[i];
        //     maxSum = Math.max(currentSum, maxSum);
        //     if (currentSum < 0) {
        //         currentSum = 0;
        //     }
        // }
        // System.out.println(maxSum);
        // // ============ Max Sum of SubArray ===================== //
        
        // // ============ Count of non-repeated digits in a range ===================== //
        
        // int n1 = 101;
        // int n2 = 200;
        // int count = 0;

        // for (int i = n1; i <= n2; i++) {

        //     int num = i;
        //     Set<Integer> set = new HashSet<>();
        //     boolean unique = true;

        //     while (num > 0) {

        //         int digit = num % 10;

        //         if (set.contains(digit)) {
        //             unique = false;
        //             break;
        //         }
        //         set.add(digit);
        //         num /= 10;
        //     }

        //     if (unique) {
        //         count++;
        //     }
        // }

        // System.out.println(count);
        
        // // ============ Count of non-repeated digits in a range ===================== //



    }

}
