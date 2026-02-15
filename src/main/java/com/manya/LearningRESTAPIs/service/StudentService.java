package com.manya.LearningRESTAPIs.service;

import com.manya.LearningRESTAPIs.DTO.AddStudentRequestDto;
import com.manya.LearningRESTAPIs.DTO.StudentDto;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;

public interface StudentService {


    StudentDto getStudentById(long studentId);


    List<StudentDto> getAllStudents();

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(Long id);

     StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}
