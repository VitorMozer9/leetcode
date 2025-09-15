package LeetCode;

public class TypeOfTriangle {
         public String triangleType(int[] nums) {
         
         if (nums.length != 3) {
            return "none";
        }

        if ((nums[0] + nums[1] <= nums[2]) || (nums[1] + nums[2] <= nums[0]) || (nums[2] + nums[0] <= nums[1])) {
            return "none"; 
        }

        for(int i = 0; i < 3; i++){           
            
                if(nums[0]  != nums[1] && nums[0] != nums[2] && nums[1] != nums[2]){
                    return "scalene";
                }else if(nums[0]  == nums[1] && nums[0] == nums[2] && nums[1] == nums[2]){
                    return "equilateral";
                }else{
                    return "isosceles";
                }
            }
        
         return null;
         
    }
    
    public static void main(String[] args) {
        int[] sides = {3,3,3};
         String teste = new TypeOfTriangle().triangleType(sides);
         System.out.println(teste);
 }
    
}
