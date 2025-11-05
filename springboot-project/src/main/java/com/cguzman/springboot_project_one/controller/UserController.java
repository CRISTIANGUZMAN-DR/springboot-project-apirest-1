package com.cguzman.springboot_project_one.controller;

import com.cguzman.springboot_project_one.entity.User;
import com.cguzman.springboot_project_one.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/project/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<User> getAll(){
        return (List<User>) userRepository.findAll();
    }

    @GetMapping("/{id}")
    public User getAllById(@PathVariable Integer id){
        return userRepository.findById(id).orElseThrow();
    }

    @PostMapping
    public User create(@RequestBody User user){
        return userRepository.save(user);
    }

    @PutMapping("/{id}")
    public User update(@PathVariable Integer id, @RequestBody User details){
        User user = userRepository.findById(id).orElseThrow();
        user.setNombre(details.getNombre());
        user.setCorreo(details.getCorreo());
        user.setTelefono(details.getTelefono());
        user.setActivo(details.isActivo());

        return userRepository.save(user);
    }

    @DeleteMapping("/id")
    public void delete(@PathVariable Integer id){
        userRepository.deleteById(id);
    }

}
