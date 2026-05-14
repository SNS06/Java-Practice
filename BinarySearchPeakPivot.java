class BinarySearchPeakPivot{
    public static void main(String[] a){
        int[] arr={7,8,9,10,0,1,2};
        System.out.println(findPeakElement(arr));
        System.out.println(findPivot(arr));
    }

public static int findPeakElement(int[] nums) {
    int low = 0, high = nums.length - 1;

    while (low < high) {
        int mid = low + (high - low) / 2;

        if (nums[mid] > nums[mid + 1]) {
            // You are in the decreasing part
            high = mid;
        } else {
            // You are in the increasing part
            low = mid + 1;
        }
    }

    // low == high is the index of a peak
    return nums[low];
}
public static int findPivot(int[] arr) {
    int low = 0, high = arr.length - 1;

    while (low < high) {
        int mid = low + (high - low) / 2;

        if (arr[mid] > arr[high]) {
            // Pivot is in the right half
            low = mid + 1;
        } else {
            // Pivot is in the left half or at mid
            high = mid;
        }
    }

    // low == high is the pivot
    return arr[low];
}

}
