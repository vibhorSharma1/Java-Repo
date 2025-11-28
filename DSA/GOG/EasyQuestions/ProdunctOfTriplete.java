public class ProdunctOfTriplete {
    static int multiply(int a,int b,int c){
        return a*b*c;
    }
    static void sortTheArray(int []a){
        if(a.length <=1) return;
        for(int i=0;i<a.length;i++){
            int small=i;
            for(int j=i+1;j<a.length;j++){
                if(a[j]<a[small]) small=j;
            }
            if(i!=small){
                a[i]=a[i]^a[small];
            a[small]=a[i]^a[small];
            a[i]=a[i]^a[small];
            }

            
        }
    }
    public static void main(String[] args) {
        
        int []a={10, 3, 5, 6, 20};
        int max=0;
        sortTheArray(a);
        for(int i:a){
            System.out.print(i+" ");
        }
        max=multiply(a[a.length-1], a[a.length-2],a[a.length-3]);
        System.out.println(max);
    }
}
