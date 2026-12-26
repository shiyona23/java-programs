
public class Palindromestring{
    public static boolean isPalindrome(String s) {
        int left = 0;
        //variable name left
        //eg
        // racecar
        //madam
        int right = s.length()-1;
        
        //left position checks left character 
        //right position checks right character 
        while (left<right){
            if (s.charAt(left)!=s.charAt(right)){
                //if two character are different this is not a palindrome
                return false;
            }
            left++;
            right--;
        }
        // if character matched
        return true;
    }
    public static void main(String[] args) {
        String s = "madam";
        if (isPalindrome(s)){
            System.out.println("yes it is");
        } else {
            System.out.println("no it is");
        }
    }
}