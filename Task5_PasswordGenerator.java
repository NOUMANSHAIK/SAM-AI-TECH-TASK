import java.security.SecureRandom;
import java.util.Scanner;

    public class Task5_PasswordGenerator
    {
        private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
        private static final String DIGITS = "0123456789";
        private static final String SPECIAL = "!@#$%^&*()-_=+";
        private static final String ALL = UPPER + LOWER + DIGITS + SPECIAL;

        public static void main(String[] args)
        {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter desired password length: ");
            int length = sc.nextInt();

            if (length < 4)
            {
                System.out.println("Length must be at least 4 to include all character types.");
                sc.close();
                return;
            }

            System.out.println("Generated password: " + generatePassword(length));

            sc.close();
        }

        private static String generatePassword(int length)
        {
            SecureRandom random = new SecureRandom();
            StringBuilder password = new StringBuilder();

            // Ensure at least one character from each category
            password.append(UPPER.charAt(random.nextInt(UPPER.length())));
            password.append(LOWER.charAt(random.nextInt(LOWER.length())));
            password.append(DIGITS.charAt(random.nextInt(DIGITS.length())));
            password.append(SPECIAL.charAt(random.nextInt(SPECIAL.length())));

            // Fill the rest randomly from all categories
            for (int i = 4; i < length; i++)
            {
                password.append(ALL.charAt(random.nextInt(ALL.length())));
            }

            // Shuffle the characters so required ones aren't always at the start
            char[] pwdArray = password.toString().toCharArray();
            for (int i = pwdArray.length - 1; i > 0; i--) {
                int j = random.nextInt(i + 1);
                char temp = pwdArray[i];
                pwdArray[i] = pwdArray[j];
                pwdArray[j] = temp;
            }

            return new String(pwdArray);
        }
    }

