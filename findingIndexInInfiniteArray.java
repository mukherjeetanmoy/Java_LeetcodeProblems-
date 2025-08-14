public class findingIndexInInfiniteArray {
    public static void main(String[] args) {
        int[] arr={ 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14,22,44,55,66,77,88,99,444,555};
        //basically we cannot use here .length functionality
        int target=9;
        System.out.println(findingIndex(arr, target));
    }
    static int findingIndex(int[] arr, int target) {
        //we will use the concept of binary search
        //we will use the concept of exponential search
        int start=0;
        int end=1;
        int ans=-1;

        //find the range where the target is present
        while (target>arr[end]) {  
            int newstart=end+1; 
            end=end +(end-start+1)*2;
            start=newstart;
        }

        while (start<=end) {
            int mid=(start+end)/2;
            if (arr[mid]==target) {
                ans=mid;
            }
            else if(arr[mid]>target){
               
                 end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        return ans;
    }
}
