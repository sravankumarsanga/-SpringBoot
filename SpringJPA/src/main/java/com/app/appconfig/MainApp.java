package com.app.appconfig;


import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.entity.EmployeeService;

public class MainApp {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext ctx =
                new AnnotationConfigApplicationContext(AppConfig.class);

        EmployeeService service = ctx.getBean(EmployeeService.class);

//        service.addEmployee(new Employee("Sravankumar", 45000));
//        service.addEmployee(new Employee("Divya", 55000));

		//        service.getEmployees().forEach(e ->
//                System.out.println(e.getName() + " " + e.getSalary()));
//        service.deleteById(1);
      service.getEmployees().forEach(e ->
              System.out.println(e.getName() + " " + e.getSalary()));
      service.UpdateById(2);
      service.getEmployees().forEach(e ->
      System.out.println(e.getName() + " " + e.getSalary()));
    }
}
