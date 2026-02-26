
public class PalindromeCheckerApp {
    public static void main(String[] args) {
        String word = "madam1";
        boolean ispalindrone = true;
        int n = word.length() - 1;
        for (int i=0; i < word.length()/2; i++){
            if (word.charAt(i) !=word.charAt(n - i)) {
                ispalindrone = false ;
                break;
            }
        }
        if (ispalindrone){
            System.out.println(word + " is a Palindrome ");
        } else {
            System.out.println(word + " is a Palindrome ");
        }

    }
}
