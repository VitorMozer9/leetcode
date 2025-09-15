package LeetCode;

public class Palindrome {
    public boolean isPalindrome(int x) {
        //i need slip the numbers of x, guard all in variables and read all, before i need a verifiction for valided numbers 
        if (x < 0){
            return false;
        }
        
        String palindrome = String.valueOf(x);
        StringBuilder inversor = new StringBuilder(palindrome);
        
        String inverso = inversor.reverse().toString();
        
        return palindrome.equals(inverso);
    }
    
    public static void main(String[] args) {
        int x = 121;
        Palindrome teste = new Palindrome();
        if (teste.isPalindrome(x)){
            System.out.println("True");
        }else{
            System.out.println("False");
        }
    }
}
