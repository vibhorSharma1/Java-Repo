import java.util.*;
public class TwoCharacter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        if(s.length()<2){
            System.out.println("0");
            return ;
        }
        if(s.length()==2){
            System.out.println("2");
            return ;
        }
        String sb=new String();
        for(int i=0;i<s.length();i++){
            if(!sb.contains(Character.toString(s.charAt(i)))){
                sb=sb+Character.toString(s.charAt(i));
            }
        }
        System.out.println(sb);
        List<String> l = new ArrayList<>();
        for(int i=0;i<sb.length()-1;i++){
            for(int j=i+1;j<sb.length();j++){
                l.add(Character.toString(sb.charAt(i))+Character.toString(sb.charAt(j)));
            }
        }
        System.out.println(l);
        int [] arr=new int [l.size()];
        for(int i=0;i<l.size();i++){
            // String re=s.replace(Character.toString(l.get(i).charAt(0)), "");
            //  re=re.replace(Character.toString(l.get(i).charAt(1)), "");
            StringBuilder re=new StringBuilder();
            for(int j=0;j<s.length();j++){
                if(s.charAt(j)==l.get(i).charAt(0) || s.charAt(j)==l.get(i).charAt(1) ){
                    re.append(s.charAt(j));
                }
            }
             System.out.println(re);
             for(int j=0;j<re.length()-2;j++){
                if((re.charAt(j)!=re.charAt(j+2))){
                     arr[i]=1;
                     break;
                }
             }
             if(arr[i]!=1){
                arr[i]=re.length();
             }
        }
        for (int i : arr) {
            System.out.print(i+" "); 
        }
        System.out.println();
        OptionalInt m=Arrays.stream(arr).max();
        int a= m.isPresent() ? m.getAsInt() : 0;
        if(a==1){
            System.out.println("0");
        }else{
            System.out.println(a);
        }
    }
}



