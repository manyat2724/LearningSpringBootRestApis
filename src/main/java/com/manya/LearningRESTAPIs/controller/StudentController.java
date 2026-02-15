package com.manya.LearningRESTAPIs.controller;

import com.manya.LearningRESTAPIs.DTO.AddStudentRequestDto;
import com.manya.LearningRESTAPIs.DTO.StudentDto;
//import com.manya.LearningRESTAPIs.entity.Student;
//import com.manya.LearningRESTAPIs.repository.StudentRepository;
import com.manya.LearningRESTAPIs.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class StudentController {
 //calling data access layer StudentRepository
    //private final StudentRepository studentRepository;
 private final StudentService studentService;
//constructor injection...bean injected
//    public StudentController(StudentRepository studentRepository) {
//        this.studentRepository = studentRepository;
//    }

    @GetMapping("/students")
    public ResponseEntity<List<StudentDto>>getAllStudents(){
       // return studentService.getAllStudents();
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
    }
    //id is path variable
    @GetMapping("/students/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable("id") long studentId){
        return ResponseEntity.ok(studentService.getStudentById(studentId));
    }

    @PostMapping("/students")
    public ResponseEntity<StudentDto> createNewStudent(@RequestBody @Valid AddStudentRequestDto addStudentRequestDto){
 return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDto));
    }
    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> deleteAStudent(@PathVariable Long id){
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();

    }
    @PutMapping("/students/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id,@RequestBody AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.ok(studentService.updateStudent(id, addStudentRequestDto));
    }
    @PatchMapping("/students/{id}")
    public ResponseEntity<StudentDto> updatePartialStudent(@PathVariable Long id, @RequestBody Map<String, Object> updates){
        return ResponseEntity.ok(studentService.updatePartialStudent(id, updates));
    }
}
