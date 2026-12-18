import java.util.Arrays;

public class DandC {

     // Merge Sort
     static void mergeSort(int[] arr, int si, int ei) {
          if (si >= ei)
               return;

          int mid = si + (ei - si) / 2;
          mergeSort(arr, si, mid);
          mergeSort(arr, mid + 1, ei);

          merge(arr, si, mid, ei);
     }

     static void merge(int[] arr, int si, int mid, int ei) {
          int[] temp = new int[ei - si + 1];
          int i = si;
          int j = mid + 1;
          int k = 0;

          while (i <= mid && j <= ei) {
               if (arr[i] < arr[j]) {
                    temp[k++] = arr[i++];
               } else {
                    temp[k++] = arr[j++];
               }
          }

          // Copy remaining elements from left half
          while (i <= mid) {
               temp[k++] = arr[i++];
          }

          // Copy remaining elements from right half
          while (j <= ei) {
               temp[k++] = arr[j++];
          }

          // Copy sorted elements back to original array
          for (int idx = 0; idx < temp.length; idx++) {
               arr[si + idx] = temp[idx];
          }
     }

     public static void main(String[] args) {
          int[] arr = { 6, 3, 9, 5, 2, 8 };
          mergeSort(arr, 0, arr.length - 1);
          System.out.println(Arrays.toString(arr)); // [2, 3, 5, 6, 8, 9]
     }
}