package com.form.Controller;

import com.form.Entity.Employee;
import com.form.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class EmployeeController {


    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody Employee employee) {
        try {
            Employee registeredUser = employeeService.registerUser(employee);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse("employee  registered successfully", registeredUser));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse("Registration failed: " + e.getMessage(), null));
        }
    }

    @GetMapping("/hello")
    public String helloWorld() {
        return "Hello World!";
    }


    static class ApiResponse {
        public String message;
        public Object data;

        public ApiResponse(String message, Object data) {
            this.message = message;
            this.data = data;
        }
    }
}
