package com.luv2code.cruddemo;

import com.luv2code.cruddemo.dao.AppDao;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(AppDao appDao){

		return runner ->{
			System.out.println("Hello World");
			createInstructor(appDao);
			//findInstructor(appDao);
			//deleteInstructor(appDao);

		};

	}

	private void deleteInstructor(AppDao appDao) {

		int theId=2;
		System.out.println("deleting instructor id : "+theId);
		appDao.deleteInstructorById(theId);
		System.out.println("Done!!!!");
	}

	private void findInstructor(AppDao appDao) {

		int theId=1;

		System.out.println("Finding instructor id : "+theId);

		Instructor tempInstructor=appDao.findInstructorById(theId);
		System.out.println("Instructor : "+tempInstructor);

	}

	private void createInstructor(AppDao appDao) {
		Instructor theInstructor=new Instructor("pathy","dorlez","pathy@luv2code.com");

		InstructorDetail theInstructorDetail=new InstructorDetail("http://www.pathyworld.com/youtube","cooking");

		theInstructor.setInstructorDetail(theInstructorDetail);
		System.out.println("instructor : "+ theInstructor);
		appDao.save(theInstructor);
		System.out.println("Done persisting.....");

	}
}
