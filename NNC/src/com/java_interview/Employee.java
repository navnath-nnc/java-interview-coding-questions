package com.java_interview;

 

public class Employee {

	private int empId;
	private String empName;
	private int deptId;
	private String status = "active";
	private String gender = "Male";
	private int salary;

	public Employee(int empId, String empName, int deptId, String status, String gender, int salary) {
		
		super();
		this.empId = empId;
		this.empName = empName;
		this.deptId = deptId;
		this.status = status;
		this.gender = gender;
		this.salary = salary;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public int getDeptId() {
		return deptId;
	}

	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	@Override
	public String toString() {
	return "Employee [empId=" + empId + ", empName=" + empName + ", deptId=" + deptId 
			+ ", status=" + status + ", Gender =" + gender
	+ ", salary=" + salary + "]";
	}
	
	
}