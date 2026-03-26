package com.appsoft.springproject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.appsoft.springproject.model.Department;
import com.appsoft.springproject.service.DepartmentService;


@Controller
public class DepartmentController {
	
	@Autowired
	private DepartmentService departmentService;
	
	@GetMapping("/department")
	public String getDepartment() {
		
		return "DepartmentForm";
	}
	
	@PostMapping("/department")
	public String postDepartment(@ModelAttribute("department") Department dept) {

		departmentService.addDept(dept);
		
		return "DepartmentForm";
	}

	@GetMapping("/departmentList")
	public String getAllDepts(Model model) {
		
		model.addAttribute("dList",departmentService.getAllDepts());
		return "DepartmentListForm";
	}
	
	@GetMapping("/department/delete")
	public String delete(@RequestParam("id") Long deptId) {
		
		departmentService.deleteDept(deptId);
		return "redirect:/departmentList";
	}
	
	
	@GetMapping("/department/edit")
	public String edit(@RequestParam("id") Long deptId,Model model) {
		
         model.addAttribute("department", departmentService.getDeptById(deptId));	
		return "DepartmentEditForm";
	}
	
	@PostMapping("/department/update")
	public String update(@ModelAttribute("department") Department dept) {
		
		departmentService.updateDept(dept);
		
		return "redirect:/departmentList";
	}
	
}
