public class Escape {
    public static void main(String[] args) {
        int[][] arr= {{-9,10,-9},{0,-9,0},{-9,-9,-9}};
        int r=0;
        int c=0;
        int sum=0;
        for(int i=r;i<r+3;i++){
            for(int j=c;j<c+3;j++){
                if(((i==r+1)&&(j==c))||((i==r+1)&&(j==c+2))){
                    continue;
                }else{
                    sum+=arr[i][j];
                }
            }
        }
        System.out.println(sum);
        System.out.println(arr.length);
    }
}
