package com.codingshuttel.LearningRESTAPIs.service.serviceimpl;

import com.codingshuttel.LearningRESTAPIs.dto.CreateNewStudentDto;
import com.codingshuttel.LearningRESTAPIs.dto.StudentDto;
import com.codingshuttel.LearningRESTAPIs.entity.Students;
import com.codingshuttel.LearningRESTAPIs.repository.StudentRepository;
import com.codingshuttel.LearningRESTAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class StudentImpliment implements StudentService {

    private final StudentRepository studentRepository;
    private  final ModelMapper modelMapper;
     @Override
     public List<StudentDto> getAllStudents(){

         List<Students> students = studentRepository.findAll();
         List<StudentDto> studentDto = students.stream().map(student-> new StudentDto(student.getId(),student.getName(),student.getEmail())).toList();
         return studentDto;
    }

    @Override
    public StudentDto getStudentById(Long id){
       Students student = studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student doesnt found for this id"));
        return modelMapper.map(student, StudentDto.class);

    }

    @Override
    public StudentDto createNewStudent(CreateNewStudentDto createNewStudentDto){
         Students newStudent= modelMapper.map(createNewStudentDto,Students.class);
         Students students=studentRepository.save(newStudent);
         return modelMapper.map(students,StudentDto.class);
    }

    @Override
    public void deleteStudentById(long id){
         if(!studentRepository.existsById(id)){
             throw new IllegalArgumentException("student does not found this id "+id);

         }
         studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(long id, CreateNewStudentDto createNewStudentDto){
         Students students= studentRepository.findById(id).
                 orElseThrow(() ->new IllegalArgumentException("student not found with this id"));
         modelMapper.map(createNewStudentDto, students);

         students = studentRepository.save(students);
         return modelMapper.map(students,StudentDto.class);
    }

    @Override
    public StudentDto updatePartialyStudent(long id , Map<String , Object> updates){

         Students students = studentRepository.findById(id).
                 orElseThrow(()-> new IllegalArgumentException("student not found"));

         updates.forEach((field,value)->{
             switch (field) {
                 case "name": students.setName((String)value);
                 break;
                 case "email":
                     students.setEmail((String) value);
                     break;
                 default:
                     throw new IllegalArgumentException("field not suppoted");
             }
         });

         Students newStudent =studentRepository.save(students);
         return modelMapper.map(newStudent,StudentDto.class);
    }
}
