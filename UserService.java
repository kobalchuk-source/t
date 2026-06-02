package org.example.tpotest;



import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository){
        this.repository = repository;
    }

    public List<User> findAll(){
        List<User> users = new ArrayList<>();
        repository.findAll().forEach(users::add);
        return users;
    }

    public Optional<User> findById(Long id){
        return repository.findById(id);
    }

    public Optional<User> findByUsername(String username){
        return repository.findByUsername(username);
    }

    public User save(User user){
        return repository.save(user);
    }


}