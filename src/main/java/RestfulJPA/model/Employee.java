package RestfulJPA.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name ="employees")
public class Employee {
@Id
int empid;
String ename;
double salary;
boolean empactive;
public Employee() {
	
}
public int getEmpid() {
	return empid;
}
public void setEmpid(int empid) {
	this.empid = empid;
}
public String getEname() {
	return ename;
}
public void setEname(String ename) {
	this.ename = ename;
}
public double getSalary() {
	return salary;
}
public void setSalary(double salary) {
	this.salary = salary;
}
public boolean isEmpactive() {
	return empactive;
}
public void setEmpactive(boolean empactive) {
	this.empactive = empactive;
}

}
