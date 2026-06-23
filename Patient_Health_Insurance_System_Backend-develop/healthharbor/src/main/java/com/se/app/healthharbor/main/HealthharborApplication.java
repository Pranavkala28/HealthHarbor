package com.se.app.healthharbor.main;

import javax.sql.DataSource;

import com.se.app.healthharbor.dao.AppointmentRepository;
import com.se.app.healthharbor.dao.DoctorRepository;
import com.se.app.healthharbor.dao.UserRepository;
import com.se.app.healthharbor.model.Doctor;
import com.se.app.healthharbor.model.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories("com.se.app.healthharbor.dao")
@EntityScan("com.se.app.healthharbor.model")
@ComponentScan("com.se.app.healthharbor")
public class HealthharborApplication implements CommandLineRunner {

	@Autowired DataSource dataSource;

    @Autowired UserRepository userRepository;
    @Autowired DoctorRepository doctorRepository;
    @Autowired AppointmentRepository appointmentRepository;

	public static void main(String[] args) {
		System.out.println("Starting...");
		SpringApplication.run(HealthharborApplication.class, args);
		System.out.println("Successfully Started");
	}

    @Override
    public void run(String... args) throws Exception {

//         User demoUser = new User();
//         demoUser.setUsername("hello2@iu.edu");
//         demoUser.setPassword("yyy");
//         demoUser.setRole("Doctor");
//         demoUser.setSecquestion1("What is your favourite city");
//         demoUser.setSecquestion2("What is the name of your first school");
//         demoUser.setAnswer1("hyderabad");
//         demoUser.setAnswer2("IU");
//
//         Doctor demoDoctor = new Doctor();
//         demoDoctor.setSpecialization("Dental");
//
//         demoUser.setDoctor(demoDoctor);
//
//         userRepository.save(demoUser);
//
//         System.out.println("Printing all data from tables");
//         System.out.println("\nUser DB");
//         for (User user : userRepository.findAll()) {
//            System.out.println(user.toString());
//         }

//        User demoUser1 = new User("demo1", "demo1@iu.edu", "123456", "patient1", "path/pathurl1");
//        User demoUser2 = new User("demo2", "demo2@iu.edu", "1234568", "patient2", "path/pathurl2");
//        userRepository.save(demoUser1);
//        userRepository.save(demoUser2);
//
//        Doctor demoUser3 = new Doctor("demo3", "medicine", "demo3@iu.edu", 888888888, Boolean.TRUE);
//        Doctor demoUser4 = new Doctor("demo4", "dental", "demo4@iu.edu", 888888889, Boolean.FALSE);
//        doctorRepository.save(demoUser3);
//        doctorRepository.save(demoUser4);
//
//        String pattern = "dd/MM/yyyy";
//        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
//
//        String date = simpleDateFormat.format(new Date());
//        System.out.println(date);
//
//        Appointment demoUser5 = new Appointment(12, "demoUser5", "demo5@iu.edu", "12/23/2023", "2:01pm");
//        Appointment demoUser6 = new Appointment(15, "demoUser6", "demo6@iu.edu", "12/23/2023", "2:02pm");
//        appointmentRepository.save(demoUser5);
//        appointmentRepository.save(demoUser6);
//
//        System.out.println("Printing all data from tables");
//        System.out.println("\nUser DB");
//        for (User user : userRepository.findAll()) {
//            System.out.println(user.toString());
//        }
//        System.out.println("\nDoctor DB");
//        for (Doctor doctor : doctorRepository.findAll()) {
//            System.out.println(doctor.toString());
//        }
//        System.out.println("\nAppointment DB");
//        for (Appointment appointment : appointmentRepository.findAll()) {
//            System.out.println(appointment.toString());
//        }
        

    }
}
