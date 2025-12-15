import java.util.HashMap;
import java.util.Map;

public class CountEmployeesByRole {
    public static void main(String[] args) {

        // Input: Employee -> Role
        Map<String, String> employeeRole = new HashMap<>();
        employeeRole.put("navin", "tl");
        employeeRole.put("Santhosh", "tl");
        employeeRole.put("ravi", "hr");
        employeeRole.put("kiran", "hr");
        employeeRole.put("Sravan", "manager");
        employeeRole.put("Pallavi", "manager");

        // Output: Role -> Count
        Map<String, Integer> roleCount = new HashMap<>();

        for (String role : employeeRole.values()) {
            roleCount.put(role, roleCount.getOrDefault(role, 0) + 1);
        }

        // Print output
        for (Map.Entry<String, Integer> entry : roleCount.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}
