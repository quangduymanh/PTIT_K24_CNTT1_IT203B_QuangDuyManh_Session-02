package Session02.Bai01;
public class Bai01 {
    public static void main(String[] args) {
        // Predicate: Kiểm tra xem một User có phải là Admin hay không
        java.util.function.Predicate<User> isAdmin = user -> user.getRole().equals("Admin");
        // Function: Chuyển đổi một đối tượng User thành một chuỗi String chứa thông tin username
        java.util.function.Function<User, String> userToString = user -> "Username: " + user.getUsername();
        // Consumer: In thông tin chi tiết của User
        java.util.function.Consumer<User> printUserDetails = user -> {
            System.out.println("Username: " + user.getUsername());
            System.out.println("Role: " + user.getRole());
        };
        // Supplier: Cung cấp một đối tượng User mặc định
        java.util.function.Supplier<User> defaultUserSupplier = () -> new User("defaultUser", "User");
        User user = defaultUserSupplier.get();
        printUserDetails.accept(user);
        System.out.println("Is Admin: " + isAdmin.test(user));
        System.out.println(userToString.apply(user));
    }
}
