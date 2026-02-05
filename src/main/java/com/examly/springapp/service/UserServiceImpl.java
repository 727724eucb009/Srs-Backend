// package com.examly.springapp.service;

// import java.util.List;
// import java.util.Optional;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;


// import com.examly.springapp.model.User;
// import com.examly.springapp.repository.UserRepository;

// @Service
// public class UserServiceImpl implements UserService {

//     @Autowired
//     UserRepository userRepository;

    
//     public User create(User user){
//         return userRepository.save(user);
//     }

 
//     public List<User> getAll(){
//         return userRepository.findAll();
//     }

 
//     public User getById(Long id){
//         return userRepository.findById(id).orElse(null);
//     }

   
//     public User update(User user, Long id){
//         if(userRepository.existsById(id)){
//             user.setUserId(id);
//             return userRepository.save(user);
//         }
//         return null;
//     }

    
//     public Boolean delete(Long id){
//         Optional<User> res = userRepository.findById(id);
//         if(res.isPresent()){
//             userRepository.delete(res.get());
//             return true;
//         }
//         return false;
//     }

//     public User findByUsername(String username) {
//         return userRepository.findByUsername(username);
//     }
   
// }
