package com.spring.hibernate_demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.spring.hibernate_demo.dao.StudentDao;
import com.spring.hibernate_demo.entity.Student;
import java.util.List;

@SpringBootApplication
public class HibernateDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(HibernateDemoApplication.class, args);
	}
	
	@Bean
	CommandLineRunner commandLineRunner(StudentDao studentDao) {
        return runner -> {
            createStudent(studentDao);
            //readStudent(studentDao);
            //queryStudents(studentDao);
        	//queryStudentLastName(studentDao);
        	//updateStudent(studentDao);
        	//deleteStudent(studentDao);
        	//deleteAllStudent(studentDao);
        };
	}
	
	private void deleteAllStudent(StudentDao studentDao) {

		System.out.println("Deleting all students ...");
		int rowsDeleted = studentDao.deleteAll();
		System.out.println("Deleted row count: " + rowsDeleted);

	}
	
	private void deleteStudent(StudentDao studentDao) {

		int id = 3;
		System.out.println("Deleting student id: " + id);

		studentDao.delete(id);

	}
	
	private void queryStudents(StudentDao studentDao) {

		List<Student> students = studentDao.findAll();

		// display students
		for (Student s : students) {
			System.out.println(s);
		}
	}
	
	
	private void readStudent(StudentDao studentDao) {
		
		System.out.println("Retreiving student id 2 ...");
		Student student = studentDao.findById(1);
		
		// display student
		System.out.println("Found the student: " + student);
	}
	
	private void createStudent(StudentDao studentDao) {
		
		System.out.println("Creating student information ...");
		Student student = new Student("Wanda",
				"Maximoff", 
				"scarletwitch@chaosmagic.com");
		
		System.out.println("Saving student information ...");
		studentDao.save(student);
		
		System.out.println("Saved! Generated id: " + student.getId());
	}
	
	private void queryStudentLastName(StudentDao studentDao) {

		List<Student> students = studentDao.findByLastName("Maximoff");

		// display students
		for (Student s : students) {
			System.out.println(s);
		}
	}
	
	private void updateStudent(StudentDao studentDao) {
		
		int id = 1;
		System.out.println("Student id: " + id);
		Student student = studentDao.findById(id);
		
		System.out.println("Updating student name ...");
		student.setFirstName("Peter");
		
		studentDao.update(student);
		
		System.out.println("Updated student information: " + student);
		
	}
}
