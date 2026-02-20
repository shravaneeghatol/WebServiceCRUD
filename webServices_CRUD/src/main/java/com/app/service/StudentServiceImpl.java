package com.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.model.Student;
import com.app.repositery.StudentRepo;

@Service
public class StudentServiceImpl implements StudentServicei{
	
	@Autowired
	StudentRepo sr;

	@Override
	public Student saveData(Student stu) 
	{
		
		return sr.save(stu);
	}

	@Override
	public List<Student> getData()
	{
	
		return sr.findAll();
	}

	@Override
	public Student getById(Integer id) 
	{
		Optional<Student> op = sr.findById(id); // it is avoid null pointer exception.
		
		if(op.isPresent())
		{
			Student student = op.get();
			return student;
		}
		return op.get();
	}
//
	@Override
	public Student updateById(Integer id, Student stu) 
	{
		Optional<Student> op =sr.findById(id);
		if(op.isPresent())
		{
		Student st =op.get();
		st.setName(stu.getName());
		st.setDept(stu.getDept());
		st.setFees(stu.getFees());
		st.setMobile(stu.getMobile());
		sr.save(st);
		return st;	
		}
		return null;
	}

	@Override
	public void deleteById(Integer id) 
	{

		sr.deleteById(id);
		
	}
	
	

}
