package com.example.StudentMangementSystem.controller;

import com.example.StudentMangementSystem.Model.AttendanceModel.Attendance;
import com.example.StudentMangementSystem.Model.UserModel.Student;
import com.example.StudentMangementSystem.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("/students")
public class StudentController {
    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    @GetMapping
    public List<Student> getAllStudents()
    {
        return studentService.findAllStudents();
    }
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id)
    {
        return studentService.findStudentById(id);
    }
    @PostMapping
    public void addStudent(@RequestBody Student student)
    {
         studentService.addStudent(student);
    }
    @PutMapping
    public void updateStudent(@RequestBody Student student)
    {
        studentService.updateStudent(student);
    }
    @DeleteMapping
    public void deleteStudentByID(@PathVariable int id) {
        studentService.deleteStudentById(id);
    }

    // Add (mark) attendance for a student
    @PostMapping("/{id}/attendance")
    public void addAttendance(@PathVariable int id, @RequestBody Attendance attendance) {
        studentService.markAttendance(id, attendance);
    }

    // Get all attendance records for a student
    @GetMapping("/{id}/attendance")
    public List<Attendance> getAttendanceByStudentId(@PathVariable int id) {
        return studentService.getAttendanceByStudentId(id);
    }

    // Delete all attendance records for a student
    @DeleteMapping("/{id}/attendance")
    public void deleteAttendanceByStudentId(@PathVariable int id) {
        studentService.deleteAttendanceByStudentId(id);
    }

}
