package com.lesson.one;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeExercise2 {


        //Intermediate: Filter a list of employees to keep those with a salary > $50,000
        public static void main(String[] args) {
            List<Employee> employees = new ArrayList<>();

            // Add a new Employees
            employees.add(new Employee("Alice", 3500.0));
            employees.add(new Employee("Bob", 4200.0));
            employees.add(new Employee("Charlie", 5000.0));
            employees.add(new Employee("Diana", 6000.0));

            // Display a list of employees
            employees.forEach(System.out::println);

            List<Employee> streamEmployee = employees.stream().filter(salary -> salary.getSalary() >= 4000.0).toList();
            streamEmployee.forEach(System.out::println);
        }
}
