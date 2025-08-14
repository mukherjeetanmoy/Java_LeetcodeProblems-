
import java.util.Arrays;

public class StartEnd {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3,3,3,3,3,3,3,3, 4, 5, 6, 7, 8, 9, 10};
        int target = 99;
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(range(arr, target)));
    }
    static int[] range(int[] arr,int target){
        int start=0;
        int end=arr.length-1;
         int start1=0;
        int end1=arr.length-1;
        int ans1=-1;
        int ans2=-1;

        while (start<=end) {
            int mid=(start+end)/2;
            if (arr[mid]==target) {
                ans1=mid;
                end=mid-1;
            }
            else if(arr[mid]>target){
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }

        while (start1<=end1) {
            int mid=(start1+end1)/2;
            if (arr[mid]==target) {
                ans2=mid;
                start1=mid+1;
            }
            else if(arr[mid]>target){
                end1=mid-1;
            }
            else{
                start1=mid+1;
            }
        }

        return new int[]{ans1, ans2};

    }
}
