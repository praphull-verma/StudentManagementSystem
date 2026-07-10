package com.praphull.StudentManagement.controller;

import com.praphull.StudentManagement.dto.StudentRequestDto;
import com.praphull.StudentManagement.dto.StudentResponseDto;
import com.praphull.StudentManagement.dto.UpdateStudentRequestDto;
import com.praphull.StudentManagement.dto.UpdateStudentResponseDto;
import com.praphull.StudentManagement.entity.Student;
import com.praphull.StudentManagement.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getStudent(@PathVariable Long id) {
        StudentResponseDto student = studentService.getStudentById(id);
        return ResponseEntity.status(HttpStatus.OK).body(student);
    }

    @PostMapping
    public ResponseEntity<StudentResponseDto> addStudent(@RequestBody StudentRequestDto student) {
        StudentResponseDto studentAdded = studentService.addStudent(student);
        return ResponseEntity.
                status(HttpStatus.CREATED).
                body(studentAdded);
    }

    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> getAllStudent() {
        List<StudentResponseDto> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        boolean studentDeleted = studentService.deleteStudentById(id);
        if (studentDeleted) {
            return ResponseEntity.status(HttpStatus.OK).body("Deleted successfully.");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found.");
    }

    @PutMapping("/{id}")
    public ResponseEntity<UpdateStudentResponseDto> updateStudent(@RequestBody StudentRequestDto studentReq, @PathVariable Long id) {

        UpdateStudentResponseDto studentResp =
                studentService.updateStudent(studentReq,id);



        return ResponseEntity.
                status(HttpStatus.CREATED).
                body(studentResp);

    }


}
