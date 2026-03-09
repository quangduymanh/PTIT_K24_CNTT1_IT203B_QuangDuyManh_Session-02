package Session02.Bai03;
public class Bai03 {
    public static void main(String[] args) {
        User user1 = new User("123456");
        User user2 = new User("");
        System.out.println("User1 authenticated: " + user1.isAuthenticated());
        System.out.println("User2 authenticated: " + user2.isAuthenticated());
        String encrypted = Authenticatable.encrypt("mypassword");
        System.out.println("Encrypted password: " + encrypted);
    }
}