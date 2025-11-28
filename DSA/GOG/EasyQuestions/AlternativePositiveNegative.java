import java.util.ArrayList;

public class AlternativePositiveNegative {

    static void rightRotate(ArrayList<Integer> arr,int start,int end){
        int temp=arr.get(end);
        for(int i=end;i>start;i--){
            arr.set(i,arr.get(i-1));
        }
        arr.set(start,temp);
    }

    static void rearrange(ArrayList<Integer> arr ){
        if(arr.size()<=1){
            return;
        }
        for(int i=0;i<arr.size();i++){
            if(arr.get(i)>=0 && i%2==1){
                for(int j=i+1;j<arr.size();j++){
                    if(arr.get(j)<0){
                        rightRotate(arr,i,j);
                        break;
                    }
                }
            }else if(arr.get(i)<0 && i%2==0){
                for(int j=i+1;j<arr.size();j++){
                    if(arr.get(j)>0){
                        rightRotate(arr,i,j);
                        break;
                    }
                }
            }
        }
    }
    public static void main(String[] args) {
        
    }
}
