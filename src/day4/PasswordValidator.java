package day4;

public class PasswordValidator {

    public static boolean isValidPassword(String password) {
        String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%&])[A-Za-z\\d@#$%&]{8,}$";
        return password.matches(regex);
    }
    public static void main(String[] args) {
        System.out.println(isValidPassword("Abc@1234"));
        System.out.println(isValidPassword("abc123"));
    }
}
