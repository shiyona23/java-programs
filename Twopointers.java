public class Twopointers {
    public static void main(String[] args) {
        int[] arr = {1, 5, 8, 10, 13, 16, 27, 32, 37, 40};
        int target = 37;
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int sum = arr[start] + arr[end];
            if (sum == target) {
                System.out.println("Pair found: " + arr[start] + "and" + arr[end]);
                break;
            }
            else if (sum > target) {
                end--;
            }
            else {
                start++;
         }
        }
    }
}

