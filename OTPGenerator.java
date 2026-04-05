import java.security.SecureRandom;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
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
    private static final int EXPIRATION_MINUTES = 5;

    // Inner class to represent an OTP with expiration
    public static class OTP {
        private final String value;
        private final Instant expiresAt;

        public OTP(String value, Instant expiresAt) {
            this.value = value;
            this.expiresAt = expiresAt;
        }

        public String getValue() {
            return value;
        }

        public Instant getExpiresAt() {
            return expiresAt;
        }

        public boolean isExpired() {
            return Instant.now().isAfter(expiresAt);
        }

        public String getFormattedExpiration() {
            return DateTimeFormatter.ISO_INSTANT.format(expiresAt);
        }
    }

    public static void main(String[] args) {
        int otpLength = 6;
        
        System.out.println("🔐 Generating Secure OTP...");
        
        // Using Functional Programming to generate OTP with expiration
        Supplier<OTP> otpSupplier = () -> {
            String otpValue = IntStream.range(0, otpLength)
                    .map(i -> DIGITS.charAt(RANDOM.nextInt(DIGITS.length())))
                    .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                    .toString();
            Instant expiresAt = Instant.now().plusSeconds(EXPIRATION_MINUTES * 60);
            return new OTP(otpValue, expiresAt);
        };

        OTP otp = otpSupplier.get();
        
        System.out.println("-------------------------------");
        System.out.println("Your Secure Token: [ " + otp.getValue() + " ]");
        System.out.println("-------------------------------");
        System.out.println("⚠️ Token expires at: " + otp.getFormattedExpiration());
        System.out.println("⚠️ Token is expired: " + otp.isExpired());
    }
}
