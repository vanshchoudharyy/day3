package day4;

public class IPv4Validator {
    public static boolean isValidIP(String ip) {
        String regex = "^((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)\\.){3}" +
                "(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)$";

        return ip.matches(regex);
    }
    public static void main(String[] args) {
        System.out.println(isValidIP("192.168.1.1"));
        System.out.println(isValidIP("256.0.0.1"));
        System.out.println(isValidIP("192.168.01.1"));
    }
}
