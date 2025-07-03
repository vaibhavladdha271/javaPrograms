package javaPrograms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorExample {

	public static void main(String[] args) {
		List<Student> students=new ArrayList<>();
		students.add(new Student(102,"Alice"));
		students.add(new Student(103,"Charlie"));
		students.add(new Student(101,"Bob"));
		
		System.out.println("Original list: "+students);

		Collections.sort(students,new Comparator<Student>() {
			public int compare(Student s1,Student s2)
			{
				return s1.name.compareTo(s2.name);
			}
		});
		
		System.out.println("Sorted by name: "+students);
		students.sort((s1,s2)->Integer.compare(s1.rollNo, s2.rollNo));
		System.out.println("Sorted by roll no:"+students);
	}

}
