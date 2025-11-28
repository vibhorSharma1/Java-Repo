import java.util.*;
// WAP to validate a userName using stack such a way.
// 1.There must be atleast 2 upper case character 
// 2.Atleast 3 lower case character
// 3.@ symbol must be there exact 1.
// 4.There must be 2 atleast underScore; 
class myStack{
    Stack stack=new Stack();
    int upeerCase=0;
    int lowerCase=0;
    int CaseAt=0;
    int underScore=0;
    void insert(String str){
        for(int i=0;i<str.length();i++){
            stack.push(str.charAt(i));
        }
    }
    boolean isValid(){
        while (!stack.empty()) {
            char c=(char)stack.peek();
            if(c>='A' && c<='Z'){
                underScore++;
            }
            if(c>='a' && c<='z'){
                lowerCase++;
            }
            if(c=='@'){
                CaseAt++;
            }
            if(c=='_'){
                underScore++;
            }
            stack.pop();
        }
        if(underScore>=2 && lowerCase>=3 && CaseAt==1 && underScore>=2){
            return true;
        }
        return false;

    }
}

public class StackQuestion6 {
    public static void main(String[] args) {
        String str="VIbhor@__";
        myStack s=new myStack();
        s.insert(str);
        if(s.isValid()){
            System.out.println("It is valid UserName");
        }else{
            System.out.println("Invalid UserName");
        }
    }
}
