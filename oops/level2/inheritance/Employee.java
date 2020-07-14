package oops.level2.inheritance;

import java.math.BigDecimal;

public class Employee extends Person{
	private String title;
	private String EmployerName;
	private String EmployerDegree;
	private BigDecimal salary;
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getEmployerName() {
		return EmployerName;
	}
	public void setEmployerName(String employerName) {
		EmployerName = employerName;
	}
	public String getEmployerDegree() {
		return EmployerDegree;
	}
	public void setEmployerDegree(String employerDegree) {
		EmployerDegree = employerDegree;
	}
	public BigDecimal getSalary() {
		return salary;
	}
	public void setSalary(BigDecimal salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return super.toString()+"Employee title=" + title + ", EmployerName=" + EmployerName + ", EmployerDegree=" + EmployerDegree
				+ ", salary=" + salary;
	}

	
	
}
