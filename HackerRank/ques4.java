import java.util.*;
public class ques4 {
    public static void main(String[] args) {
        List<Integer> score = new ArrayList<>();
        List<Integer> result = new ArrayList<>();
        result.add(0);
        result.add(0);
        score.add(12);
        score.add(24);
        score.add(10);
        score.add(24);
        int min=score.get(0);
        int max=score.get(0);
        for(int i=1;i<score.size();++i){
            if(min>score.get(i)) {
                min = score.get(i);
                result.set(1,result.get(1)+1);
            } else if(max<score.get(i)){
                max = score.get(i);
                result.set(0,result.get(0)+1);
            }
        }
        System.out.println(result);
    }
}
