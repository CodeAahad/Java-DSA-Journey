package java_revision;

public class LargestElement {
    public static void main(String[] args){
        int[] arr = {9,5,2};

        System.out.println(LargestElement(arr));
    }

    public static  int LargestElement(int[] arr){
        int large = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if( arr[i]>large){
                large=arr[i];
            };
        }
        return large;
    }
}
