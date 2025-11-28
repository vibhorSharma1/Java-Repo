
class ques3{
    public static void main(String[] args){
     StringBuilder sb = new StringBuilder("12:37:07PM");
     if(sb.charAt(sb.length()-2)=='P'){
        if(sb.substring(0,2)=="12"){
            System.out.println(sb.substring(0,sb.length()-2));
          }else{
            int a=12 +  Integer.parseInt(sb.substring(0,2));
            sb.replace(0, 2,String.valueOf(a));
            System.out.println(sb.substring(0,sb.length()-2));
          }
     }else{
        if(sb.substring(0,2)=="12"){
            sb.replace(0, 2, "00");
            System.out.println(sb.substring(0,sb.length()-2));
        }else{
            System.out.println(sb.substring(0,sb.length()-2));
        }
     }
    }
}