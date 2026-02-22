public class BinarySearch {
    public static void main(String[] args) {
        
   

        int arr[] = {2, 4, 6, 8, 10, 12};   // Sorted array
        int key = 8;

        int low = 0;
        int high = arr.length - 1;
        int mid;

        for (; low <= high; ) {   // for loop instead of while
            mid = (low + high) / 2;

            if (arr[mid] == key) {
                System.out.println("Element found at index " + mid);
                break;
            }
            else if (arr[mid] < key) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        if (low > high)
            System.out.println("Element not found");
    }
}
    
