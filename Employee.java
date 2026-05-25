
package com.assignment1;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employee {

	private int id;
	private String name;
	private String department;
	private double salary;
	private boolean activeStatus;

	public Employee(int id, String name, String department, double salary, boolean activeStatus) {
		this.id = id;
		this.name = name;
		this.department = department;
		this.salary = salary;
		this.activeStatus = activeStatus;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getDepartment() {
		return department;
	}

	public double getSalary() {
		return salary;
	}

	public boolean isActiveStatus() {
		return activeStatus;
	}
	
	public class EmployeeStreamProcessing
	{
		
		public static void main(String[] args)
		{
			
			List<Employee> employees= Arrays.asList(new Employee(101,"Arun","IT",75000,true)
					,new Employee(102,"priya","HR",55000,true)
					,new Employee(103,"Rahul","Finance",90000,true)
					,new Employee(104,"Sneha","IT",65000,true)
					,new Employee(105,"Kiran","Fianace",85000,true));
			
			//1. Employees with salary > 60000
			
			System.out.println("\n1 .Employees with salary > 60000");
			
			employees.stream().filter(e -> e.getSalary()>60000).forEach(e-> 
			System.out.println(e.getId()+" "+e.getName()+" "+e.getDepartment()+" "+e.getSalary()));
			
			//2 . Convert employee names to uppercase
			
			System.out.println("\n2 . Convert employee names to uppercase");
			
			employees.stream().map(e -> e.getName().toUpperCase()).forEach(System.out::println);
			
			//3 . Sort employees by salary descending
			
			System.out.println("\n3 . Sort employees by salary descending");
			
			employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed())
			.forEach(e->System.out.println(e.getName()+ " "+e.getSalary()));
			
			//4 . Find Count of active Employees
			
			System.out.println("\n4 . Find Count of active Employees");
			
			long count= employees.stream().filter(Employee::isActiveStatus).count();
			
			System.out.println(" Active Employees "+count);
			
			//5 . Group Employees by department
			
			System.out.println("\n5 . Group Employees by department");
			
			Map<String , List<Employee>> group=employees.stream()
					.collect(Collectors.groupingBy(Employee::getDepartment));
			
			group.forEach((dept, empList)-> {
				
				System.out.println(dept);
				empList.forEach(emp -> System.out.println(emp.getName()));
				
			});
			
			//6 . Find Highest salaried Employee
			
			System.out.println("\n6. Find Highest salaried Employee");
			
			Employee highest=employees.stream().max(Comparator.comparing(Employee::getSalary)).orElse(null);
			
			System.out.println(highest.getName()+ " "+highest.getSalary());
			
			//7 . Second Highest Salary employee
			
			System.out.println("\n7 . Second Highest Salary employee");
			Employee secondHighest = employees.stream().
					sorted(Comparator.comparing(Employee::getSalary).reversed())
					.skip(1).findFirst().orElse(null);
			
			System.out.println(secondHighest.getName()+" "+secondHighest.getSalary());
			
			
			
			
			
		}
	}
	
	
	

}
