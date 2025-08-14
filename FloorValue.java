public class FloorValue {

    public static void main(String[] args) {
        int[] arr = {2,44,66,77,88,99,122,344,566,777};
        int target =400;
        int ans= floor(arr, target);
        System.out.println("the floor value of "+target +" is : "+ans);

    }
    static int floor(int[] arr ,int target){
        int start =0;
        int end =arr.length-1;
        while(start<end){
            int mid=(start+end)/2;
            if(arr[mid]==target){
                return arr[mid];
            }
            else if(arr[mid]>target){
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        return arr[end];
    }
}
