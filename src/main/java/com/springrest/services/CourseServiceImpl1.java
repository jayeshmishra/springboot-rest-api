//package com.springrest.services;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.stream.Collectors;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.springrest.dao.CourseDao;
//import com.springrest.entities.Course;
//
//@Service
//public class CourseServiceImpl1 implements CourseService {
//
//	@Autowired
//	private CourseDao courseDao;
//
////	public CourseServiceImpl() {
////		// TODO Auto-generated constructor stub
////		
////	}
//
//	@Override
//	public List<Course> getCourse() {
//		// TODO Auto-generated method stub
//		return courseDao.findAll();
//	}
//
//	@Override
//	public Course getCourse(long courseId) {
//
//		return courseDao.getOne(courseId);
//	}
//
//	@Override
//	public Course addCourse(Course course) {
//
//		courseDao.save(course);
//		return course;
//	}
//
//	@Override
//	public Course updateCourse(Course course) {
//		courseDao.save(course);
//		return course;
//	}
//
//	@Override
//	public void deleteCourse(long parseLong) {
//
//		Course entity=courseDao.getOne(parseLong);
//		courseDao.delete(entity);
//	}
//
//}
