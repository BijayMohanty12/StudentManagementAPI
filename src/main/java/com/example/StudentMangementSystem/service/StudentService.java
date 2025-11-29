package com.example.StudentMangementSystem.service;

import com.example.StudentMangementSystem.Model.AttendanceModel.Attendance;
import com.example.StudentMangementSystem.Model.UserModel.Student;
import com.example.StudentMangementSystem.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.List;
@Controller
public class StudentService {
 private final StudentRepository studentRepository;

   @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void addStudent(Student student)
    {
        studentRepository.saveStudent(student);
    }
    public void updateStudent(Student student)
    {
       studentRepository.updateStudent(student);
    }
    public List<Student> findAllStudents()
    {
       return studentRepository.findAllStudents();
    }
    public Student findStudentById(int customer_id)
    {
        return studentRepository.findStudentById(customer_id);
    }

    public void deleteStudentById(int student_id)
    {
        studentRepository.deleteStudentById(student_id);
    }

    public void markAttendance(int student_id, Attendance attendance)
    {
        studentRepository.markAttendance(student_id,attendance);


    }
    public  List<Attendance> getAttendanceByStudentId(int student_id){
       return studentRepository.getAttendanceByStudentId( student_id);
    }
    public void deleteAttendanceByStudentId(int student_id)
    {
        studentRepository.deleteAttendanceByStudentId(student_id);
    }
}
