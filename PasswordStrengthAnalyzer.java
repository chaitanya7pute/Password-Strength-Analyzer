// Task-1: Password Strength Analyzer

    // import → Tells Java to include extra tools (called libraries).
    // java.util → A package that contains useful classes like Scanner, Random, and List.
    // * → Means “import everything” from that package.
import java.util.*;

public class PasswordStrengthAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter your password: ");
        
            // sc.nextLine() → Reads the whole line typed by the user.
        String password = sc.nextLine();

            // score → Variable to track password strength.           
            // Starts at 0.
         int score = 0;

        // ✅ Length check:
            // password.length() → Counts characters in the password.
            // If ≥ 8, add 1 point to score.
        if (password.length() >= 8) score++;

        // ✅ Uppercase check:
            // matches → Checks if text fits a pattern (called regex).
            // .*[A-Z].* → Means “contains at least one uppercase letter.”
            // If true, add 1 point.
        if (password.matches(".*[A-Z].*")) score++;

        // ✅ Lowercase check:
        if (password.matches(".*[a-z].*")) score++;

        // ✅ Digit check:
            // Checks for digits (0–9).
        if (password.matches(".*[0-9].*")) score++;

        // ✅ Special character check:
            // Checks for special characters.
        if (password.matches(".*[!@#$%^&*].*")) score++;

        // ❌ Common weak password check:
            // List → A collection of items.
            // Arrays.asList(...) → Quickly creates a list of common weak passwords.
        List<String> weakPasswords = Arrays.asList("123456", "password", "qwerty", "abc123", "111111");
        
            // If the entered password is in that list, reset score to 0 (always weak).
        if (weakPasswords.contains(password)) score = 0;

        // 🔎 Strength rating
            // if (score <= 2) → Weak password.
        if (score <= 2) {
            System.out.println("\nStrength: Weak [X]");
            
                // Calls suggestPassword() if weak/moderate.
            suggestPassword();
        
            // else if (score == 3 || score == 4) → Moderate password.    
        } else if (score == 3 || score == 4) {
            System.out.println("\nStrength: Moderate [!]");
            suggestPassword();

            // Strong password.     
        } else {
            System.out.println("\nStrength: Strong [OK]");
        }
    }

    // 🔧 Suggest stronger password:
    public static void suggestPassword() {
        
            // All possible characters for a strong password.
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*";
        
            // StringBuilder sb → Efficient way to build a string step by step.
        StringBuilder sb = new StringBuilder();
        
            // Random rand → Generates random numbers.
        Random rand = new Random();
        
            // for loop (i = 0; i < 12; i++) → Runs 12 times to create a 12‑character password.
        for (int i = 0; i < 12; i++) {

                // sb.append(...) → Adds that character to the password.
                // rand.nextInt(chars.length()) → Picks a random index from chars.
            sb.append(chars.charAt(rand.nextInt(chars.length())));
        }
        System.out.println("\nSuggested Strong Password: " + sb.toString());
    }
}
