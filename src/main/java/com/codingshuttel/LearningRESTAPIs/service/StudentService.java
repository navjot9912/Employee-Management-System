package com.codingshuttel.LearningRESTAPIs.service;


import com.codingshuttel.LearningRESTAPIs.dto.CreateNewStudentDto;
import com.codingshuttel.LearningRESTAPIs.dto.StudentDto;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface StudentService {

    List<StudentDto> getAllStudents();
    StudentDto getStudentById(Long id);
    StudentDto createNewStudent(CreateNewStudentDto createNewStudentDto);
    void deleteStudentById(long id);
     StudentDto updateStudent(long id, CreateNewStudentDto createNewStudentDto);

    StudentDto updatePartialyStudent(long id, Map<String, Object> updates);
}