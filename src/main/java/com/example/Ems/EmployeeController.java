package com.example.Ems;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class EmployeeController {
	@Autowired
   private EmployeeService  service;
  
	@GetMapping("/")
   public  String viewHomePage(Model model)
   {
	   model.addAttribute("employees" , service .getAllEmployees());
	   return  "list";
   }
   @GetMapping("/list")
   public String  listEmployees(Model model)
   {
	   model.addAttribute("employees",service.getAllEmployees());
	   return "list"; 
   } 
   @GetMapping("/add")
public String  addEmployeeForm(Model model)
   {
	   model.addAttribute("employees",new Employee());
	   return "add"; 
   } 
   
   @PostMapping("/save")
   public String  saveEmployee(@ModelAttribute("employee")  Employee  employee)
      {
   	 service.saveEmployee(employee); 
   	   return "redirect:/list"; 
      } 
   @GetMapping("/edit/{id}")
   public String  editEmployeeForm(@PathVariable Long id, Model model)
      {
	   Employee employee = service.getEmployeebyid(id);
   	   model.addAttribute("employees",employee);
   	   return "edit" ; 
      } 
   @PostMapping("/edit/{id}")
   public String  updateEmployeeForm(@PathVariable  Long id, @ModelAttribute Employee employee)
      {
   	   employee.setId(id);
   	   service.saveEmployee(employee); 
   	   return "redirect:/list" ; 
      }
   @GetMapping("delete/{id}")
   public String  deleteEmployeeForm(@PathVariable  Long id)
      {
   	   service.deleteEmployee(id);
   	   return "redirect:/list" ; 
       }
}