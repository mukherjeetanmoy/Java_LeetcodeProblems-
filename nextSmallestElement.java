public class nextSmallestElement {
    public static void main(String[] args) {
       char [] arr={'a','d','e','f','g','h','i','j','k','v','z'};
       
        char  target='z';
        System.out.println(element(arr, target));

    }
    static char element(char[] arr,char target){

        int start=0;
        int end=arr.length-1;

        while (start<=end) {
            int mid =(start+end)/2;
            if (arr[mid]>target) {
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        //to wrap around the values we need to use modulo functionality
        return arr[start%arr.length];

    }
}
