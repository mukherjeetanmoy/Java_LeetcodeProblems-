public class ceiling_of_number {
  static int findCeiling(int[] arr, int target) {
        int start=0;
        int end= arr.length-1;
        int mid;
        while (start<=end) {
            mid=start+(end-start)/2;
            if (target==arr[mid]) {
                return arr[mid];
            }
            else if(target<arr[mid]){
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
      

       return arr[start];
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 8, 10, 11, 12, 19};
        int target = 12;
        System.out.println("Ceiling of " + target + " is: " + findCeiling(arr, target));
    }
}