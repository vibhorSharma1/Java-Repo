public class ReverceArray {
    
    public static void main(String[] args) {
        int []arr={1,2,3,4,5};
        int a=0;
        int b=arr.length-1;
        int temp=0;
        while(a<b){
            temp=arr[a];
            arr[a]=arr[b];
            arr[b]=temp;
            a++;b--;
        }
    }
}
