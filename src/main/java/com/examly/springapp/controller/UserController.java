// package com.examly.springapp.controller;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.security.access.prepost.PreAuthorize;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.web.bind.annotation.DeleteMapping;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.PutMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.examly.springapp.model.User;
// import com.examly.springapp.service.UserServiceImpl;

// import jakarta.validation.Valid;

// @RestController
// @RequestMapping("/api/users")
// public class UserController {
//     @Autowired
//     UserServiceImpl userServiceImpl;
    
//     @Autowired
//     PasswordEncoder passwordEncoder;

//     @PostMapping()
//     @PreAuthorize("hasRole('ADMIN')")
//     public ResponseEntity<User> create(@Valid @RequestBody User user) {
//         user.setPassword(passwordEncoder.encode(user.getPassword()));
//         User res = userServiceImpl.create(user);
//         if(res == null){
//             return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//         }
//         res.setPassword(null); // Don't return password
//         return new ResponseEntity<>(res, HttpStatus.CREATED);
//     }

//     @GetMapping()
//     @PreAuthorize("hasRole('ADMIN') or hasRole('HR')")
//     public ResponseEntity<List<User>> getAll() {
//         List<User> res = userServiceImpl.getAll();
//         res.forEach(user -> user.setPassword(null)); // Don't return passwords
//         return new ResponseEntity<>(res, HttpStatus.OK);
//     }

//     @GetMapping("/{id}")
//     @PreAuthorize("hasRole('ADMIN') or hasRole('HR')")
//     public ResponseEntity<User> getById(@PathVariable Long id) {
//         User res = userServiceImpl.getById(id);
//         if(res == null){
//             return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//         }
//         res.setPassword(null); // Don't return password
//         return new ResponseEntity<>(res, HttpStatus.OK);
//     }

//     @PutMapping("/{id}")
//     @PreAuthorize("hasRole('ADMIN')")
//     public ResponseEntity<User> update(@Valid @RequestBody User user, @PathVariable Long id){
//         if(user.getPassword() != null && !user.getPassword().isEmpty()) {
//             user.setPassword(passwordEncoder.encode(user.getPassword()));
//         }
//         User res = userServiceImpl.update(user, id);
//         if(res == null){
//             return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//         }
//         res.setPassword(null); // Don't return password
//         return new ResponseEntity<>(res, HttpStatus.OK);
//     }

//     @DeleteMapping("/{id}")
//     @PreAuthorize("hasRole('ADMIN')")
//     public ResponseEntity<Boolean> delete(@PathVariable Long id) {
//         Boolean res = userServiceImpl.delete(id);
//         if(res){
//             return new ResponseEntity<>(true, HttpStatus.OK);
//         }
//         return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//     }
// }
