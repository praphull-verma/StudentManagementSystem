package com.praphull.StudentManagement.service;

import com.praphull.StudentManagement.StudentManagementApplication;
import com.praphull.StudentManagement.dto.StudentRequestDto;
import com.praphull.StudentManagement.dto.StudentResponseDto;
import com.praphull.StudentManagement.dto.UpdateStudentRequestDto;
import com.praphull.StudentManagement.dto.UpdateStudentResponseDto;
import com.praphull.StudentManagement.entity.Student;
import com.praphull.StudentManagement.exception.DuplicateResourceException;
import com.praphull.StudentManagement.exception.ResourceNotFoundException;
import com.praphull.StudentManagement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public StudentResponseDto getStudentById(Long id) {

        Student studentResponse = studentRepository.
                findById(id).
                orElseThrow(() ->
                        new ResourceNotFoundException("Student with id " + id +" not found"));

        return mapToResponseDto(studentResponse);


//        Optional<Student> studentToGet = studentRepository.findById(id);
////        if(studentToGet.isEmpty()){
////            return null;
////        }
////        return mapToResponseDto(studentToGet.get());
////
////        return studentToGet.map(this::mapToResponseDto).orElse(null);
//        return mapToResponseDto(studentToGet.get());



    }

    public StudentResponseDto addStudent(StudentRequestDto requestDto) {
        Student student = mapToEntity(requestDto);

        if(emailExist(student)){
            throw new DuplicateResourceException("Student with "+student.getEmail()+" already exists.");
        }

        Student savedStudent = studentRepository.save(student);
        return mapToResponseDto(savedStudent);

    }


    public List<StudentResponseDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students.stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    public void deleteStudentById(Long id) {
     Student studentToBeDeleted = studentRepository
             .findById(id)
             .orElseThrow(() -> new ResourceNotFoundException("Student with "+ id + " not found."));
     studentRepository.delete(studentToBeDeleted);

    }

    public UpdateStudentResponseDto updateStudent(UpdateStudentRequestDto studentReq, Long id) {

        Student existingStudent =
                studentRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Student with "+
                                        id +
                                        " not found"));




        existingStudent.setName(studentReq.getName());
        existingStudent.setRollNo(studentReq.getRollNo());
        existingStudent.setSubject(studentReq.getSubject());
        existingStudent.setUpdatedAt(LocalDateTime.now());

        Student savedStudent = studentRepository.
                save(existingStudent);
        return mapToUpdateDto(savedStudent);
    }

    private Student mapToEntity(StudentRequestDto requestDto) {
        Student student = new Student();
        student.setName(requestDto.getName());
        student.setEmail(requestDto.getEmail());
        student.setSubject(requestDto.getSubject());
        student.setRollNo(requestDto.getRollNo());
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());


        return student;

    }

    private StudentResponseDto mapToResponseDto(Student studentResponse) {
        StudentResponseDto responseDto = new StudentResponseDto();
        responseDto.setName(studentResponse.getName());
        responseDto.setEmail(studentResponse.getEmail());
        responseDto.setId(studentResponse.getId());
        responseDto.setCreatedAt(studentResponse.getCreatedAt());
        responseDto.setUpdatedAt(studentResponse.getUpdatedAt());
        responseDto.setRollNo(studentResponse.getRollNo());

        return responseDto;

    }

    private UpdateStudentResponseDto mapToUpdateDto(Student student) {

        UpdateStudentResponseDto createStudentResponseDto = new UpdateStudentResponseDto();
        createStudentResponseDto.setName(student.getName());
        createStudentResponseDto.setRollNo(student.getRollNo());
        createStudentResponseDto.setSubject(student.getSubject());
        createStudentResponseDto.setId(student.getId());
        createStudentResponseDto.setEmail(student.getEmail());
        createStudentResponseDto.setMessage("Student updated successfully.");
        createStudentResponseDto.setUpdatedAt(student.getUpdatedAt());

        return createStudentResponseDto;
    }


    //Not a good method for millions of emails.
    private boolean emailExist(Student student){
        return studentRepository.existsByEmail(student.getEmail());
    }


}
