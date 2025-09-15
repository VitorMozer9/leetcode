package LeetCode;

public class TwoSum {  
    public int[] twoSum(int[] nums, int target) {
        //recive two enters, and sum accordingly yours position in the array exemple , ricive a array [1,2,3] and target 5, return array [1,2] positions of sum
        
        //for each i , i have a numer of array, but i need too a positions
//        int Ai = 0;
//        int Aj = 0;
//        boolean rodando = true;
        
        for(int i = 0; i < nums.length; i++){
            for(int j = i +1; j < nums.length; j++){
                if(nums[i] + nums[j] == target){
                    //System.out.println("AQUI: i " + nums[i] + " j: " + nums[j]);
                    
                    return new int[]{i,j};
                    
                }
               
            }
          
        }
        return null;
    }
    
    public static void main(String[] args) {
        int[] array = {1,2,3,4};
        int[] teste = new TwoSum().twoSum(array, 5);
        
        System.out.println(teste);
        
    }
}
