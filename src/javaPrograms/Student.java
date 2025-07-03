package javaPrograms;

public class Student {
	int rollNo;
	String name;
	
	public Student(int rollNo,String name)
	{
		this.rollNo=rollNo;
		this.name=name;
	}
	
	public String toString() {
		return "Student{roll no:"+rollNo+",name:"+name+"}";
	}

}
