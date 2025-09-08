
import java.util.Arrays;


public class MainProgram {

    public static void main(String[] args) {
        // write your test code here
        int[] array = {3, 1, 5, 99, 3, 12};
    }
    
    public static int smallest(int[] arr) {
        int smallest = arr[0];
        
        for (int i : arr) {
            if (i < smallest) {
                smallest = i;
            }
        }
        
        return smallest;
    }
    
    public static int indexOfSmallest(int[] arr) {
        int smallest = smallest(arr);
        
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == smallest) {
                return i;
    
            }
        }
        return -1;
    }
    
    public static int indexOfSmallestFrom(int[] arr, int start) {
        int smallest = arr[start];
        int index = start;
        
        for (int i = start; i < arr.length; i++) {
            if (arr[i] < smallest) {
                smallest = arr[i];
                index = i;
            }
        }
        
        return index;
    }
    
    public static void swap(int[] arr, int index1, int index2) {
        
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
        

    }
    
    public static void sort(int[] array) {
        System.out.println(Arrays.toString(array)); // Print array state at the start of each pass
        for (int i = 0; i < array.length; i++) {
            // Find the index of the smallest element in the unsorted part
            int smallestIndex = indexOfSmallestFrom(array, i);
            
            // Swap the smallest element found with the element at the current position
            swap(array, i, smallestIndex);
            
            System.out.println(Arrays.toString(array)); // Print array state after each swap
        }
    }

}
