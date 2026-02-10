package com.in;

import com.in.repository.DepartmentRepository;
import com.in.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application implements CommandLineRunner {


    private EmployeeRepository employeeRepository;

    public Application(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    private DepartmentRepository departmentRepository;


	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

    @Override
    public void run(String... args) throws Exception {




      /*
        Department department=new Department("Operations");


        Employee emp1=new Employee("Praveen",department);
        Employee emp2=new Employee("Pavan",department);
        Employee emp3=new Employee("Ram",department);

        employeeRepository.save(emp1);
        employeeRepository.save(emp2);
        employeeRepository.save(emp3);

        */



    }
}
