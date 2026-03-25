package day4;

import java.util.*;
import java.util.regex.*;

public class ServerLogAnalyzer {
    public static void analyzeLogs(List<String> logs) {
        String regex = "\\[(.*?)\\]\\s\\[(.*?)\\].*IP:\\s(\\d+\\.\\d+\\.\\d+\\.\\d+)";
        Pattern pattern = Pattern.compile(regex);
        int errorCount = 0;
        Set<String> uniqueIPs = new HashSet<>();
        for (String log : logs) {
            Matcher matcher = pattern.matcher(log);
            if (matcher.find()) {
                String dateTime = matcher.group(1);
                String level = matcher.group(2);
                String ip = matcher.group(3);
                if (level.equals("ERROR")) {
                    errorCount++;
                    uniqueIPs.add(ip);
                }

                // Debug (optional)
                // System.out.println(dateTime + " | " + level + " | " + ip);
            }
        }
        System.out.println("REPORT");
        System.out.println("Total ERROR logs: " + errorCount);
        System.out.println("Unique IPs causing errors:");

        for (String ip : uniqueIPs) {
            System.out.println(ip);
        }
    }
    public static void main(String[] args) {

        List<String> logs = Arrays.asList(
                "[2023-10-27 14:32:01] [ERROR] User login failed for IP: 192.168.0.155 - Timeout",
                "[2023-10-27 14:33:10] [INFO] User login success for IP: 192.168.0.101",
                "[2023-10-27 14:35:22] [ERROR] Payment failed for IP: 192.168.0.155 - Timeout",
                "[2023-10-27 14:36:45] [WARN] Slow response from IP: 192.168.0.200",
                "[2023-10-27 14:40:00] [ERROR] DB connection failed for IP: 192.168.0.201"
        );
        analyzeLogs(logs);
    }
}
