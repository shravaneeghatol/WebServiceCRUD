package com.app.service;

import java.util.List;

import com.app.model.Student;

public interface StudentServicei {

 public	Student saveData(Student stu);

public List<Student> getData();

public Student getById(Integer id);
//
public Student updateById(Integer id, Student stu);

public void deleteById(Integer id);

}
