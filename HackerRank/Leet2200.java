import java.util.ArrayList;
import java.util.List;

class Leet2200{

    class Solution {
    public List<Integer> findKDistantIndices(int[] nums, int key, int k) {
        List<Integer>  result = new ArrayList<>();
        List<Integer> index=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if (nums[i] == key) {
                index.add(i);
            }
        }

        for(int i=0;i<nums.length;i++){
            for(int j=0;i<index.size();j++){
                if((nums[i]-index.get(j))<=k){
                    result.add(i);
                }
            }
        }
        return result;
    }
}
class Solution {
    public List<Integer> findKDistantIndices(int[] nums, int key, int k) {
        List<Integer> result = new ArrayList<>();
        List<Integer> index = new ArrayList<>();

        // Store all indices of the key in the array
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == key) {
                index.add(i);
            }
        }

        // Check for k-distant indices
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < index.size(); j++) {
                if (Math.abs(i - index.get(j)) <= k) {
                    result.add(i);
                    break; // No need to check further once a match is found
                }
            }
        }

        return result;
    }
}

    public static void main(String[] args){

    }
}