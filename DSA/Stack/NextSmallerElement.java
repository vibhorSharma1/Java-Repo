import  java.util.*;

class Class{
    boolean isSmaller(int a,int b){
        if(a>b){
            return true;
        }
        return false;
    }
    int nextSmaller(Stack s,int number,int index){
        if(s.size()<=index){
            return -1;
        }
        if((int)s.elementAt(index)<number){
            return (int)s.elementAt(index);
        }else {

          return   nextSmaller(s,number,index+1);
        }

    }

    List<Integer> getNextSmallerElement(Stack s,List<Integer> result,int index){
        if(s.size()==result.size()){
            return result;
        }
        int number=nextSmaller(s,(int)s.elementAt(index),index);
        result.add(number);
        getNextSmallerElement(s,result,index+1);
        return result;
    }
}

public class NextSmallerElement {
    public static void main(String args[]){
        Class c=new Class();

//        List<Integer> arr=new ArrayList<>();
        Stack arr=new Stack();
        arr.add(12);
        arr.add(11);
        arr.add(19);
        arr.add(46);
        arr.add(7);
        arr.add(42);
        arr.add(53);
        arr.add(40);
//        List<Integer> result=new ArrayList<>();
//        for(int i=0;i<arr.size();i++){
//            int flag=0;
//            for(int j=i+1;j<arr.size();j++){
//                if(c.isSmaller(arr.get(i), arr.get(j) )){
//                    result.add(arr.get(j));
//                    flag++;
//                    break;
//                }
//            }
//            if(flag==0){
//                result.add(-1);
//            }
//
//        }

        List<Integer> result=new ArrayList<>();
        c.getNextSmallerElement(arr,result,0);
        System.out.println(result);
    }
}
