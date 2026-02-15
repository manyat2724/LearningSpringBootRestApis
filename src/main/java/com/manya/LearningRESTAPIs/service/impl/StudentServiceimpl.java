package com.manya.LearningRESTAPIs.service.impl;

import com.manya.LearningRESTAPIs.DTO.AddStudentRequestDto;
import com.manya.LearningRESTAPIs.DTO.StudentDto;
import com.manya.LearningRESTAPIs.entity.Student;
import com.manya.LearningRESTAPIs.repository.StudentRepository;
import com.manya.LearningRESTAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceimpl implements StudentService {
    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper; //bean injected automatically which was confiured earlier
    @Override
    public StudentDto getStudentById(long studentId) {
        Student student= studentRepository.findById(studentId).orElseThrow(()->new IllegalArgumentException("Student not found with ID: "+studentId));
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    //getAllStudents returns all StudentDTO of corresponding student in persistance layer
    //can be done using stream and for loop
    public List<StudentDto> getAllStudents() {
        List<Student> students=studentRepository.findAll();
        List<StudentDto> studentDtoList=students.stream().map(student -> new StudentDto(student.getId(),student.getName(),student.getEmail())).toList();

        return studentDtoList;
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newStudent=modelMapper.map(addStudentRequestDto,Student.class);
        Student student=studentRepository.save(newStudent);
     return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student does not exists by id: "+id);
        }

        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto) {
        Student student= studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found with ID: "+id));
        modelMapper.map(addStudentRequestDto,student);
       student= studentRepository.save(student);
       return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student= studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found with ID: "+id));
    updates.forEach((field, value ) -> {
         switch (field){
             case "name":student.setName((String)value);break;
             case "email":student.setEmail((String) value);break;
             default:
                 throw new IllegalArgumentException("Field is not supported");
         }
        });
                Student  savedStudent= studentRepository.save(student);
                 return modelMapper.map(savedStudent,StudentDto.class);
    }
}
