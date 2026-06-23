package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
	@Autowired
	private StudentRepository studentRepository;
	
	public Student saveStudent(Student student) {
		return studentRepository.save(student);
	}
	
	public List<Student> getAllStudents(){
		return studentRepository.findAll();
	}
	
	public Optional<Student> getStudentByID(Long id){
		return studentRepository.findById(id);
	}
	
	public Student updateStudent( Long id, Student studentDetails) {
		Student student1 = studentRepository.findById(null).
				orElseThrow(() -> new RuntimeException("Student not found with id: " +id));
		student1.setFirstName(studentDetails.getFirstName());
		student1.setLastName(studentDetails.getLastName());
		student1.setEmail(studentDetails.getEmail());
		return studentRepository.save(student1);
	}
	
	public void deleteStudent(Long id) {
		studentRepository.deleteById(id);
	}
}
