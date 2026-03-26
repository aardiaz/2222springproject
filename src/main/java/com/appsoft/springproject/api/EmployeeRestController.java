package com.appsoft.springproject.api;

import java.util.List;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.appsoft.springproject.model.Employee;
import com.appsoft.springproject.model.Product;
import com.appsoft.springproject.repository.ProductRepository;
import com.appsoft.springproject.service.EmployeeService;
import com.appsoft.springproject.utils.ResponseMessage;

@RestController
@RequestMapping("/api/emp")
public class EmployeeRestController {

	@Autowired
	private EmployeeService empService;
	
	@Autowired
	private ProductRepository  prodRepo;

	@GetMapping("/all")
	public List<Employee> getAll() {

		return empService.getAllEmps();
	}

	@GetMapping("/{id}")
	public Employee getONe(@PathVariable("id") Long id) {

		return empService.getEmpById(id);
	}

	@PostMapping("/add")
	public ResponseEntity<String> add(@RequestBody Employee emp) {

		empService.addEmp(emp);
		return ResponseEntity.ok("employee added");
	}

	@DeleteMapping("/delete")
	public String delete(@RequestParam("id") Long id) {

		empService.deleteEmp(id);
		return "delete success";
	}

	@PutMapping("/update")
	public ResponseEntity<ResponseMessage> update(@RequestBody Employee emp) {

		empService.updateEmp(emp);
		
		ResponseMessage message = ResponseMessage.builder()
				.message("employee data updated ")
				.success(true)
				.status(HttpStatus.OK)
				.build();

		return new ResponseEntity<>(message, HttpStatus.OK);
	}

	
	
	// call rest api
	@GetMapping("/load")
	public String  loadProductData() {
		
		RestTemplate  temp = new RestTemplate();
		Product[] products= temp.getForObject("https://fakestoreapi.com/products", Product[].class);
		
		prodRepo.saveAll(List.of(products));
		
		return "data loaded success";
	}
	
}
