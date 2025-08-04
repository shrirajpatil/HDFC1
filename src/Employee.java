public class Employee {

    String employeeName;
    String employeeDesignation;
    double employeeSalary;
    String employeeDOB;
    String employeeAddress;

    public void displayEmployeeDetails(){
        System.out.println("   Employee Details   ");
        System.out.println("Name:" + employeeName);
        System.out.println("Designation:" + employeeDesignation);
        System.out.println("Salary:"+ employeeSalary);
        System.out.println("DOB:" + employeeDOB);
        System.out.println("Address:" + employeeAddress);
    }
}
