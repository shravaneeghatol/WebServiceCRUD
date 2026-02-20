package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.app.model.Student;
import com.app.service.StudentServicei;

@RestController
public class StudentController {
	
	@Autowired
	StudentServicei ssi;
	
	@PostMapping("/student")
	public Student saveData(@RequestBody Student stu)
	{
		return ssi.saveData(stu);
	}
	
	@GetMapping("/student")
	public List<Student> getData()
	{
		return ssi.getData();
	}
	
	@GetMapping("/student/{id}")
	public Student getById(@PathVariable Integer id)
	{
		System.out.println(id);
		Student student = ssi.getById(id);
		return student;
	}
	
	@PutMapping("/student/{id}")
	public Student updateById(@PathVariable Integer id, @RequestBody Student stu)
	{
		return ssi.updateById(id,stu);
	}
	
	@DeleteMapping("/student/{id}")
	public void deleteById(@PathVariable Integer id)
	{
		ssi.deleteById(id);
	}

}
