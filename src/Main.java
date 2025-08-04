//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee();

        emp.employeeName="Shriraj";
        emp.employeeDesignation="SDE";
        emp.employeeSalary=80000.0;
        emp.employeeDOB="23-march-2004";
        emp.employeeAddress="Jalgaon";

        emp.displayEmployeeDetails();
    }
}