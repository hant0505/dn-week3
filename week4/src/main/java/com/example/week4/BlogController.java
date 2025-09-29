package com.example.week4;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/blogs")
public class BlogController {

    @Autowired
    private BlogRepository blogRepo;

    @Autowired
    private UserRepository userRepo;

    // GET all
    @GetMapping
    public List<Blog> all() {
        return blogRepo.findAll();
    }

    // GET one
    @GetMapping("/{id}")
    public Blog one(@PathVariable Long id) {
        return blogRepo.findById(id).orElseThrow();
    }

    // POST create
    @PostMapping
    public Blog create(@RequestBody Blog b) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        User author = userRepo.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
        b.setAuthor(author);
        return blogRepo.save(b);
    }


    // PUT update
    @PutMapping("/{id}")
    public Blog update(@PathVariable Long id, @RequestBody Blog b) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        Blog blog = blogRepo.findById(id).orElseThrow();
        if (!blog.getAuthor().getUsername().equals(username)) {
            throw new RuntimeException("Bạn không có quyền sửa blog này");
        }

        blog.setTitle(b.getTitle());
        blog.setContent(b.getContent());
        return blogRepo.save(blog);
    }



    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        blogRepo.deleteById(id);
    }
}
