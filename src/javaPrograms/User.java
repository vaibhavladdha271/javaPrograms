package javaPrograms;

public class User {
	private String firstName;
	private String lastName;
	private String email;
	private int age;
	private int salary;
	private String department;
	public User(String firstName, String lastName, String email,int age, int salary, String department) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.age = age;
		this.salary = salary;
		this.email = email;
		this.department = department;
	}
	public String getFirstName() {
		return firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public int getAge() {
		return age;
	}
	public int getSalary() {
		return salary;
	}
	public String getEmail() {
		return email;
	}
	public String getDepartment() {
		return department;
	}

}
