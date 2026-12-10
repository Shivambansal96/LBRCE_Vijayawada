
public class QuestiosNotCoveredInClass {

    public static void main(String[] args) {

        // // =========== Reconstruct a Sentence =========== //
        // String paragraph = "The sun is hot. programming is very \n fun today.";
        // String[] sentences = paragraph.split("\\.");
        // StringBuilder result = new StringBuilder();
        // for (String sentence : sentences) {
        // sentence = sentence.trim().replaceAll("\\s+", " ");
        // if (sentence.isEmpty()) {
        // continue;
        // }
        // String[] words = sentence.split(" ");
        // if (words.length < 5) {
        // StringBuilder reversed = new StringBuilder();
        // for (int i = words.length - 1; i >= 0; i--) {
        // reversed.append(words[i]);
        // if (i > 0) {
        // reversed.append(" ");
        // }
        // }
        // sentence = reversed.toString();
        // }
        // sentence = sentence.substring(0, 1).toUpperCase()
        // + sentence.substring(1);
        // if (result.length() > 0) {
        // result.append(" ");
        // }
        // result.append(sentence);
        // }
        // System.out.println(result);
        // // =========== Reconstruct a Sentence =========== //

        // // ============= MINIMUM GIFTS =============== //
        // int[] rank = {1, 2, 3, 2, 1};
        // int n = rank.length;
        // int[] gifts = new int[n];
        // // Every employee gets at least one gift
        // Arrays.fill(gifts, 1);
        // // Left to right traversal
        // for (int i = 1; i < n; i++) {
        // if (rank[i] > rank[i - 1]) {
        // gifts[i] = gifts[i - 1] + 1;
        // }
        // }
        // // Right to left traversal
        // for (int i = n - 2; i >= 0; i--) {
        // if (rank[i] > rank[i + 1]) {
        // gifts[i] = Math.max(gifts[i], gifts[i + 1] + 1);
        // }
        // }
        // // Calculate total gifts
        // int total = 0;
        // for (int gift : gifts) {
        // total += gift;
        // }
        // System.out.println(total);
        // // ============= MINIMUM GIFTS =============== //
        // // ============= min subArray sum =============== //

        // int n = 4;
        // int k = 3;

        // int[] num = {20, 7, 5, 4};

        // // Create Max Heap
        // PriorityQueue<Integer> pq
        // = new PriorityQueue<>(Collections.reverseOrder());

        // int sum = 0;

        // // Insert elements into Max Heap
        // for (int i = 0; i < n; i++) {
        // pq.add(num[i]);
        // sum += num[i];
        // }

        // // Perform K operations
        // for (int i = 0; i < k; i++) {

        // // Get maximum element
        // int max = pq.poll();

        // // Replace maximum with half (rounded up)
        // int updated = (max + 1) / 2;

        // // Update sum
        // sum = sum - max + updated;

        // // Insert updated element
        // pq.add(updated);
        // }

        // System.out.println(sum);

        // // ============= min subArray sum =============== //
        // // ============= Minimum Number of Railway Platforms =============== //
        // // ============= Floyd's Triangle (Reverse) =============== //

        // int num = 1;

        // for (int i = 1; i <= n; i++) {

        // int start = num + i - 1;

        // for (int j = 1; j <= i; j++) {
        // System.out.print(start-- + " ");
        // }

        // num += i;
        // System.out.println();
        // }
        // // ============= Floyd's Triangle (Reverse) =============== //

    }
}
