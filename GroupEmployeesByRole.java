import java.util.*;

public class GroupEmployeesByRole {
    public static void main(String[] args) {

        // Input: Employee -> Role
        Map<String, String> employeeRole = new HashMap<>();
        employeeRole.put("navin", "tl");
        employeeRole.put("Santhosh", "tl");
        employeeRole.put("ravi", "hr");
        employeeRole.put("kiran", "hr");
        employeeRole.put("Sravan", "manager");
        employeeRole.put("Pallavi", "manager");

        // Output: Role -> List of Employees
        Map<String, List<String>> roleEmployees = new HashMap<>();

        for (Map.Entry<String, String> entry : employeeRole.entrySet()) {
            String employee = entry.getKey();
            String role = entry.getValue();

            // if role not present, create new list
            roleEmployees.putIfAbsent(role, new ArrayList<>());

            // add employee to role
            roleEmployees.get(role).add(employee);
        }

        // Print output
        for (Map.Entry<String, List<String>> entry : roleEmployees.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
