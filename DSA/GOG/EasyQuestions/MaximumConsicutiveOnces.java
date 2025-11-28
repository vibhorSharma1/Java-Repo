public class MaximumConsicutiveOnces {
    public static void main(String[] args) {
        int []a={0,1,0,1,1,1,1};
        int max=0;
        int onesCount=0;
        int zerosCount=0;
        for(int i:a){
            if(i==0){
                zerosCount++;
                onesCount=0;
            }else{
                onesCount++;
                if(onesCount>max){
                    max=onesCount;
                }
            }
        }
    }
}
