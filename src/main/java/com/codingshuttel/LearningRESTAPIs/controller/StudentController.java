package com.codingshuttel.LearningRESTAPIs.controller;


import com.codingshuttel.LearningRESTAPIs.dto.CreateNewStudentDto;
import com.codingshuttel.LearningRESTAPIs.dto.StudentDto;
import com.codingshuttel.LearningRESTAPIs.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
public class StudentController {

  private final StudentService studentService;

    @GetMapping("/student")
    public ResponseEntity<List<StudentDto>> getStudent(){
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
    }
    @GetMapping("/student/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getStudentById(id));
    }

    @PostMapping("/student")
    public ResponseEntity<StudentDto> createNewStudent( @RequestBody @Valid CreateNewStudentDto createNewStudentDto){

        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(createNewStudentDto));
    }

    @DeleteMapping("/student/{id}")
    public ResponseEntity<Void> deleteAStudent(@PathVariable long id){
        studentService.deleteStudentById(id);
       return ResponseEntity.noContent().build();
    }

    @PutMapping("/student/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable long id,@RequestBody CreateNewStudentDto createNewStudentDto){
       return  ResponseEntity.ok(studentService.updateStudent(id,createNewStudentDto));
    }

    @PatchMapping("/student/{id}")
    public ResponseEntity<StudentDto> updatePartialyStudent(@PathVariable long id , @RequestBody Map<String, Object> updates ){
        return ResponseEntity.ok(studentService.updatePartialyStudent(id,updates));
    }

}
