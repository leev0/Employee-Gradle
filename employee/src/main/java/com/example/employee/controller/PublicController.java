//package com.example.employee.controller;
//
//import com.example.employee.service.UserDetailsServiceImpl;
//import io.swagger.v3.oas.annotations.Operation;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequiredArgsConstructor
//public class PublicController {
//
//    private UserDetailsServiceImplervice userDetailsServiceImplervice;
//
//    private AuthenticationManager authenticationManager;
//
//    @PostMapping("/sign-up")
//    @Operation(description = "create new user")
//    public ResponseEntity<?>  signUp(){
//        return new ResponseEntity<>(HttpStatus.CREATED);
//        userDetailsServiceImplervice.
//    }
//
//    @PostMapping("/login")
//    @Operation(description = "login user")
//    public ResponseEntity<>  login(@RequestBody User user){
//        authenticationManager.authenticate()
//        return new ResponseEntity<>(HttpStatus.CREATED);
//        userDetailsServiceImplervice.
//    }
//}
