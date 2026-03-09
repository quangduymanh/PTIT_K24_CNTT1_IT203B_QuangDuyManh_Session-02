package Session02.Bai02;
@FunctionalInterface
interface PasswordValidator {
    boolean isValid(String password);
}
public class Bai02 {
    public static void main(String[] args) {
        // Lambda rút gọn từ Anonymous Class
        PasswordValidator validator = password -> password.length() >= 8;
        // Test 2 mật khẩu
        String password1 = "12345678";
        String password2 = "1234";
        System.out.println(password1 + " - " + validator.isValid(password1));
        System.out.println(password2 + " - " + validator.isValid(password2));
    }
}