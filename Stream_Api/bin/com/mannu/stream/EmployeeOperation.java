package com.mannu.stream;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class EmployeeOperation {

	public static void main(String[] args) {
		
	 List<Employee> employees = new ArrayList<Employee>();
	 
	 employees.add(new Employee(1, "Alice", 30, "Female", "HR", 2015, 50000));
	 employees.add(new Employee(2, "Bob", 25, "Male", "IT", 2018, 60000));
	 employees.add(new Employee(3, "Charlie", 28, "Male", "Finance", 2016, 55000));
	 employees.add(new Employee(4, "Diana", 32, "Female", "IT", 2014, 70000));
	 employees.add(new Employee(5, "Ethan", 26, "Male", "Marketing", 2019, 45000));
	 employees.add(new Employee(6, "Fiona", 29, "Female", "Sales", 2017, 52000)); // NEW Dept
	 employees.add(new Employee(7, "George", 35, "Male", "Finance", 2012, 75000));
	 employees.add(new Employee(8, "Hannah", 24, "Female", "Operations", 2020, 43000)); // NEW Dept
	 employees.add(new Employee(9, "Ian", 31, "Male", "IT", 2013, 68000));
	 employees.add(new Employee(10, "Jane", 27, "Female", "Finance", 2021, 48000));

	 employees.add(new Employee(11, "Kevin", 33, "Male", "HR", 2011, 53000));
	 employees.add(new Employee(12, "Laura", 29, "Female", "Marketing", 2016, 47000));
	 employees.add(new Employee(13, "Mike", 26, "Male", "IT", 2022, 62000));
	 employees.add(new Employee(14, "Nina", 28, "Female", "Finance", 2018, 59000));
	 employees.add(new Employee(15, "Oscar", 34, "Male", "IT", 2010, 72000));
	 employees.add(new Employee(16, "Paula", 31, "Female", "HR", 2013, 51000));
	 employees.add(new Employee(17, "Quentin", 27, "Male", "Legal", 2020, 46000)); // NEW Dept
	 employees.add(new Employee(18, "Rachel", 30, "Female", "Finance", 2017, 56000));
	 employees.add(new Employee(19, "Steve", 36, "Male", "R&D", 2009, 80000)); // NEW Dept
	 employees.add(new Employee(20, "Tina", 25, "Female", "HR", 2023, 48000));


     // task -1 Count the number of male and female employees
  
      Map<String, Long> countMaleAndFemale = employees.stream()
      .collect(Collectors.groupingBy(Employee::getGender
      ,Collectors.counting()));
      System.out.println(countMaleAndFemale);
      System.out.println();
      
      // 2. Print the names of all departments
      
        List<String> deptName = employees.stream()
        .map(Employee::getDepartment)
        .distinct()
        .collect(Collectors.toList());
        System.out.println(deptName);
        System.out.println();
      
  // 🔹 3. Average age of male and female employees
        
   Map<String,Double> averageAgeMaleAndFemale = employees.stream()
       .collect(Collectors.groupingBy(Employee::getGender
     ,Collectors.averagingDouble(Employee::getAge)));
     System.out.println(averageAgeMaleAndFemale);
     
     System.out.println();
     
  // task -4 Find the highest paid employee
     Employee employee = employees.stream()
     .max(Comparator.comparingDouble(Employee::getSalary))
     .get();
     System.out.println(employee);
     System.out.println("==================");
     
   // task-5 Group employees by department
         Map<String, List<Employee>> empByDept = employees.stream()
         .collect(Collectors.groupingBy(Employee::getDepartment));
        empByDept.forEach((dept, empList) -> {
        	System.out.println(dept);
        	empList .forEach(System.out::println);
        });
        System.out.println(empByDept);
   System.out.println();
   
   // task- 6. Find the average salary of each department
   
   Map<String, Double> averageSalaryByDept = employees.stream()
   .collect(Collectors.groupingBy(Employee::getDepartment
   ,Collectors.averagingDouble(Employee::getSalary)));
   System.out.println(averageSalaryByDept);
   System.out.println();
   
   // task-7 Get names of employees who joined after 2015
        List<String> empNameJoiningAfter2015 = employees.stream()
        .filter(e->e.getyearOfJoining()>2015)
        .map(Employee::getName)
        .collect(Collectors.toList());
        System.out.println(empNameJoiningAfter2015);
        System.out.println();
	
        // task-8 Find the youngest male employee in the IT department
        
        Employee youngestMaleEmployeeInIT = employees.stream()
        .filter(e->e.getDepartment().equalsIgnoreCase("IT"))
        .collect(Collectors.minBy(Comparator.comparing(Employee::getAge)))
        .get();
        System.out.println(youngestMaleEmployeeInIT);
        System.out.println();
        
        // task - 9. Find the employee with the longest tenure
         Employee seniorEmployee = employees.stream()
         .min(Comparator.comparingInt(Employee::getyearOfJoining))
         .get();
         System.out.println(seniorEmployee);
         System.out.println("=========================");
         
     // task-10 Sort employees by salary (descending)
         employees.stream()
         .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
         .forEach(System.out::println);
         
   // task-11 Find second highest salary in the entire employee list   
         
         Double secondHighestSalary = employees.stream()
         .map(Employee::getSalary)
         .sorted(Comparator.reverseOrder())
         .skip(1)
         .findFirst()
         .get();
         System.out.println(secondHighestSalary);
         System.out.println();
         
  // task-12 Get a department-wise list of employee names
         
            Map<String, List<String>> empNameWiseDepartment = employees.stream()
            .collect(Collectors.groupingBy(Employee::getDepartment
           ,Collectors.mapping(Employee::getName
           , Collectors.toList())));
          System.out.println(empNameWiseDepartment);     
          System.out.println("-----------------------------------------------------");
          
   // task-13 Find the average and total salary of the organization
     DoubleSummaryStatistics salary = employees.stream()
     .collect(Collectors.summarizingDouble(Employee::getSalary));
          System.out.println("totalSalary : " +  salary.getSum());
          System.out.println("Average Salary : " + salary.getAverage());
        System.out.println();
        
     // task-14 Count number of employees in each department
        
     Map<String, Long> empCountByDept = employees.stream()
     .collect(Collectors.groupingBy(Employee::getDepartment
     ,Collectors.counting()));
     System.out.println(empCountByDept);
     
     System.out.println("--------------------------------------------");
     
     // task -15 Find top 3 highest paid employees
     
     List<Double> top3Salary = employees.stream()
     .map(Employee::getSalary)
     .sorted(Comparator.reverseOrder())
     .limit(3)
     .collect(Collectors.toList());
        System.out.println(top3Salary);
        System.out.println();
        
   // task-16 Find department with the highest average salary
        
        String deptHighestAverageSalary = employees.stream()
        .collect(Collectors.groupingBy(Employee::getDepartment
        ,Collectors.averagingDouble(Employee::getSalary)))
        .entrySet()
        .stream()
        .max(Map.Entry.comparingByValue())
        .map(Map.Entry::getKey)
        .orElse("NO DATA");
        System.out.println("Department whose get Highest Average Salary : " + deptHighestAverageSalary);
        System.out.println();
        
  // task-17 Find any employee from “IT” department who joined before 2015
        Optional<Employee> ifAny = employees.stream()
        .filter(e->e.getDepartment().equals("IT") && e.getyearOfJoining()<2015)
        .findAny();
         ifAny.ifPresent(System.out::println);   
         System.out.println();
         
  // task-18 how many male and female employee in finance department.
         Map<String, Long> countGenderInFinance = employees.stream()
         .filter(e->e.getDepartment().equalsIgnoreCase("finance"))
         .collect(Collectors.groupingBy(Employee::getGender,Collectors.counting()));
         System.out.println(countGenderInFinance);
     System.out.println();
     
     // task-19 find the average salary of male and female employee
     
     Map<String, Double> averageSalaryOfMaleAndFemale = employees.stream()
     .collect(Collectors.groupingBy(Employee::getGender
    ,Collectors.averagingDouble(Employee::getSalary)));
     System.out.println("Average Salary of male and female employee : " + averageSalaryOfMaleAndFemale);
   System.out.println();
   
   // task-20 find dept it and got salary of each emp of it department
   Map<String, List<Double>> salaryByDept = employees.stream()
   .collect(Collectors.groupingBy(Employee::getDepartment
	,Collectors.mapping(Employee::getSalary
    , Collectors.toList())));
   
   List<Double> salaries = salaryByDept.get("IT");
   System.out.println("IT : " + salaries);
   System.out.println();
   
   // task-21 list down the names of all employee in each department
     Map<String, List<String>> nameEmpOfDeptWise = employees.stream()
     .collect(Collectors.groupingBy(Employee::getDepartment
    ,Collectors.mapping(Employee::getName, Collectors.toList())));
   System.out.println(nameEmpOfDeptWise);
   
	}
}
