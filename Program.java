public class Program {
    public static void main(String[] args) {
        // Problem 1 (lower severity): Unused variable
        // Typical compiler warning: unused variable
        int unusedValue = 42;

        // Problem 2 (high severity – security): Hardcoded secret + weak crypto
        // Typical findings: hardcoded credential / use of weak cryptographic algorithm
        String hardcodedPassword = "SuperSecretPassword123!";
        byte[] passwordBytes = hardcodedPassword.getBytes();

        try {
            // Intentionally using a broken algorithm (MD5)
            java.security.MessageDigest md5 = java.security.MessageDigest.getInstance("MD5");
            byte[] hash = md5.digest(passwordBytes);
            System.out.println("Password hash (insecure): " + bytesToHex(hash));
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Hello from the sample app.");
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02X", b));
        }
        return sb.toString();
    }
}
