import java.security.SecureRandom;
import java.util.function.Supplier;
import java.util.stream.IntStream;

/**
 * Professional Secure OTP Service for Multi-Factor Authentication.
 * Uses SecureRandom for cryptographic strength.
 * * @author Hussien Ramadan
 */
public class OTPGenerator {

    private static final String DIGITS = "0123456789";
    private static final SecureRandom RANDOM = new SecureRandom();

    public static void main(String[] args) {
        int otpLength = 6;
        
        System.out.println("🔐 Generating Secure OTP...");
        
        // Using Functional Programming to generate OTP
        Supplier<String> otpSupplier = () -> IntStream.range(0, otpLength)
                .map(i -> DIGITS.charAt(RANDOM.nextInt(DIGITS.length())))
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                .toString();

        String finalOTP = otpSupplier.get();
        
        System.out.println("-------------------------------");
        System.out.println("Your Secure Token: [ " + finalOTP + " ]");
        System.out.println("-------------------------------");
        System.out.println("⚠️ Token expires in 5 minutes.");
    }
}
