package com.example.week4;

import java.util.List;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository repo;

    // GET all
    @GetMapping
    public List<User> all() {
        return repo.findAll();
    }

    // GET one
    @GetMapping("/{id}")
    public User one(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

    // POST create
    @PostMapping
    public User create(@RequestBody User u) {
        return repo.save(u);
    }
    // @PatchMapping("/{id}")
    // public User partialUpdate(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
    //     User user = repo.findById(id).orElseThrow();

    //     if (updates.containsKey("email")) {
    //         user.setEmail((String) updates.get("email"));
    //     }
    //     if (updates.containsKey("username")) {
    //         user.setUsername((String) updates.get("username"));
    //     }
    //     if (updates.containsKey("password")) {
    //         user.setPassword((String) updates.get("password"));
    //     }

    //     return repo.save(user);
    // }
    @PutMapping("/{id}")
    public User partialUpdate(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        User user = repo.findById(id).orElseThrow();

        if (updates.containsKey("email")) {
            user.setEmail((String) updates.get("email"));
        }
        if (updates.containsKey("username")) {
            user.setUsername((String) updates.get("username"));
        }
        if (updates.containsKey("password")) {
            user.setPassword((String) updates.get("password"));
        }

        return repo.save(user);
    }


    // DELETE
    @DeleteMapping("/{id}")
    public void del(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
