public class Day7 {

    public static void main(String[] args) {

        // // ============ Convert camelCasing to a sentence ===================== //
        // String s = "myNameIsShivamBansal";
        // // String res = "";
        // StringBuilder res = new StringBuilder();
        // for (int i = 0; i < s.length(); i++) {
        // Character ch = s.charAt(i);
        // if(ch >= 'A' && ch <= 'Z') {
        // // res += ' ';
        // res.append(' ');
        // }
        // // res += ch;
        // res.append(ch);
        // }
        // // System.out.println(res.toLowerCase());
        // System.out.println(res.toString().toLowerCase());
        // // ============ Convert camelCasing to a sentence ===================== //
        // // ============ Longest substring ===================== //
        // String s = "abdcabcdbpb";
        // HashSet<Character> set = new HashSet<>();
        // int left = 0;
        // int maxLen = 0;
        // for(int right = 0; right < s.length(); right++) {
        // while(set.contains(s.charAt(right))) {
        // set.remove(s.charAt(left));
        // left++;
        // }
        // set.add(s.charAt(right));
        // int window = right - left + 1;
        // maxLen = Math.max(maxLen, window);
        // }
        // System.out.println(maxLen);
        // // ============ Longest substring ===================== //
        // // ============ Minimum number of operations to convert all numbers same
        // ===================== //
        // int[] arr = {1, 2, 3, 4};
        // int mid = arr.length / 2;
        // int noOfOperations = 0;
        // for(int i = 0; i < arr.length; i++) {
        // noOfOperations += Math.abs(arr[i] - arr[mid]);
        // }
        // System.out.println(noOfOperations);
        // // ============ Minimum number of operations to convert all numbers same
        // ===================== //
        // int[] nums = {1, 3, 4, 6, 8, 10};
        // int[] queries = {6, 1};
        // Arrays.sort(nums);
        // int n = nums.length;
        // long[] pre = new long[n + 1];
        // for (int i = 0; i < n; i++) {
        // pre[i + 1] = pre[i] + nums[i];
        // }
        // List<Long> ans = new ArrayList<>();
        // for (int q : queries) {
        // int l = 0, r = n;
        // while (l < r) {
        // int mid = l + (r - l) / 2;
        // if (nums[mid] < q) {
        // l = mid + 1;
        // }else {
        // r = mid;
        // }
        // }
        // long left = (long) q * l - pre[l];
        // long right = pre[n] - pre[l] - (long) q * (n - l);
        // ans.add(left + right);
        // }
        // System.err.println(ans);
        // // ====== Minimum Operations to Make All Array Elements Equal ====== //
        // ArrayList<Integer> arr = new ArrayList<>();
        // int[] nums = {3, 4, 6, 8, 10}; // 31, 11,
        // int[] queries = {6, 1}; // 11, 26
        // int n = nums.length;
        // int q = queries.length;
        // int totalSum = 0;
        // for (int i = 0; i < nums.length; i++) {
        // totalSum += nums[i];
        // }
        // for (int i = 0; i < queries.length; i++) {
        // int res = totalSum - queries[i] - n - 1;
        // arr.add(res);
        // }
        // System.out.println(arr);
        // // ====== Minimum Operations to Make All Array Elements Equal ====== //
        // // ====== Deliver within fuel Capacity ====== //
        // int[] gas = {1, 2, 3, 4, 5};
        // int[] cost = {3, 4, 5, 1, 2};

        // int start = 0;
        // int currentTotal = 0;
        // int totalFuel = 0;

        // for (int i = 0; i < gas.length; i++) {
        // int diff = gas[i] - cost[i];

        // totalFuel += diff;
        // currentTotal += diff;

        // if (currentTotal < 0) {
        // start++;
        // currentTotal = 0;
        // }
        // }

        // if (totalFuel != 0) {
        // System.out.println(-1);
        // return;
        // }

        // System.out.println(start);

        // // ====== Deliver within fuel Capacity ====== //
        // // ====== Reverse Vowels of a String ====== //

        String s = "hello";

        StringBuilder sb = new StringBuilder(s);

        int left = 0;
        int right = s.length() - 1;
        String vowels = "AEIOUaeiou";

        while (left <= right) {

            Character leftChar = sb.charAt(left);
            Character rightChar = sb.charAt(right);

            if (vowels.indexOf(leftChar) != -1 && vowels.indexOf(rightChar) != -1) {
                sb.setCharAt(left, rightChar);
                sb.setCharAt(right, leftChar);
                left++;
                right--;
            } else if (vowels.indexOf(leftChar) != -1) {
                right--;
            } else if (vowels.indexOf(rightChar) != -1)
                left++;
            else {
                left++;
                right--;
            }

        }

        System.out.println(sb.toString());
        // // ====== Reverse Vowels of a String ====== //

    }
}
