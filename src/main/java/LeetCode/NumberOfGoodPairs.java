package LeetCode;

public class NumberOfGoodPairs {
    public int numIdenticalPairs(int[] nums) {
        int incrementa = 0;
        for(int i = 0; i < nums.length; i++){
            for(int j = i +1; j < nums.length; j++){
                
                if(nums[i] == nums[j]){
                    ++incrementa;
                    //System.out.println("Good Pairs: ["+ i + ","+j+"]");
                }
            }
        }
        return incrementa;
    }
    
    
    public static void main(String[] args) {
        int[] array = {1,2,3,1,1,3};
        int teste = new NumberOfGoodPairs().numIdenticalPairs(array);
        System.out.println(teste);
    }
}
