
public class Selectionsort {
    public static void main(String[] args) {
        int[] arr = {38, 31, 20, 14, 30};
        for (int i = 0; i < arr.length - 1; i++) {
         int minIndex = i;
          for (int j = i + 1; j < arr.length; j++) {
           if (arr[j] < arr[minIndex]) {
             minIndex = j;
              }
            }
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
        for (int value : arr) {
            System.out.println(value);
        }
    }
}
