package com.example.StudentMangementSystem.repository;

import com.example.StudentMangementSystem.Model.AttendanceModel.Attendance;
import com.example.StudentMangementSystem.Model.UserModel.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class StudentRepository  {
    public final JdbcTemplate jdbcTemplate;

@Autowired
    public StudentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public void  saveStudent(Student student)
    {
        String sql= "Insert into student(name,email,age) VALUES(?,?,?)";
        try {
            int rows = jdbcTemplate.update(sql,student.getName(),student.getEmail(),student.getAge());
            if (rows > 0) {
                System.out.println("Data is successfully added");
            }
            else{
                System.out.println("Data is not successfully added");
            }
        }
        catch (DataAccessException e)
        {
            System.out.println(e.getMessage());
        }
    }
    public void updateStudent(Student student)
    {
       String sql ="Update student SET name=?,email=?,age=? where id=?";
       try {
           int rows = jdbcTemplate.update(sql, student.getName(), student.getEmail(), student.getAge());
           if (rows > 0) {
               System.out.println("Data is successfully update");
           }
           else{
               System.out.println("Data is not successfully update");
           }

       } catch (DataAccessException e)
       {
           System.out.println(e.getMessage());
       }

    }

    public void deleteStudentById(int student_id)
    {
        String sql="Delete From student Where student_id=?";
        try {
            int rows = jdbcTemplate.update(sql, student_id);
            if (rows > 0) {
                System.out.println("Data is successfully update");
            }
            else{
                System.out.println("Data is not successfully update");
            }

        } catch (DataAccessException e)
        {
            System.out.println(e.getMessage());
        }

    }
    public List<Student> findAllStudents() {
        String sql = "Select *From student";
        List<Student> studentList = null;
        try {
            //Used for SELECT multiple rows.
            studentList = jdbcTemplate.query(sql, (rs, rowNum) -> {
                Student student = new Student();
                student.setName(rs.getString(1));
                student.setEmail(rs.getString(2));
                student.setAge(rs.getInt(3));
                return student;
            }
            );
        } catch (DataAccessException e) {
            System.out.println(e.getMessage());
        }
        return studentList;
    }
    public Student findStudentById(int student_id){
        String sql="Select * From student Where student_id=?";
        //Used for SELECT a single row.
        return jdbcTemplate.query(sql,(rs, rowNum) -> {
            Student s = new Student();
            s.setName(rs.getString(1));
            s.setEmail(rs.getString(2));
            s.setAge(rs.getInt(3));
            return s;
        },student_id).stream().findFirst().orElse(null);

    }
    public void markAttendance(int student_id, Attendance attendance)
    {



    }
    public List<Attendance> getAttendanceByStudentId(int studentId)
    {


        return null;
    }
    public void deleteAttendanceByStudentId(int studentId)
    {

    }

}
