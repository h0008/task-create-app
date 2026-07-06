package com.example.taskcreate.repository;

import com.example.taskcreate.model.User;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.ArrayList;

@Repository
public class UserRepository {
    private final List<User> users = new ArrayList<>();
    public UserRepository() {
        users.add(new User(1L, "alice", "alice@example.com", "admin"));
        users.add(new User(2L, "bob", "bob@example.com", "user"));
        users.add(new User(3L, "carol", "carol@example.com", "user"));
    }
    public List<User> findAll() { return users; }
    public User findById(Long id) {
        return users.stream().filter(u -> u.getId().equals(id)).findFirst().orElse(null);
    }
}
