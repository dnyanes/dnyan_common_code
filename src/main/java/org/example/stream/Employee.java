package org.example.stream;

public final class Employee {

    private final Integer empId;
    private final String name;
    private final Integer deptId;
    private final StringBuilder status;
    private final Double salary;

    public Employee(Integer empId, String name, Integer deptId, StringBuilder status, Double salary) {
        this.empId = empId;
        this.name = String.valueOf(name);
        this.deptId = deptId;
        this.status = new StringBuilder(status);
        this.salary = salary;
    }

    public Integer getEmpId() {
        return empId;
    }

    public String getName() {
        return name;
    }

    public Integer getDeptId() {
        return deptId;
    }

    public StringBuilder getStatus() {
        return new StringBuilder(status);
    }

    public Double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", name='" + name + '\'' +
                ", deptId=" + deptId +
                ", status='" + status + '\'' +
                ", salary=" + salary +
                '}';
    }
}
