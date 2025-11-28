class SecondLargestElement{
    static int secondLargest(int[] arr){
        int largest=arr[0];
        int secondLargest=0;
        int thirdLargest=0;

        for(int i=0;i<arr.length;i++){
             if(arr[i]>largest){
                 thirdLargest=secondLargest;
                secondLargest=largest;
                largest=arr[i];
            }
        }
        if(secondLargest==0) return -1;
        else return secondLargest;
    }
    public static void main(String args[]){
        int []arr={1,2,3,4,5,6,1,2,3};
        System.out.println(secondLargest(arr));
    }
}