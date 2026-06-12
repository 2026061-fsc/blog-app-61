package com.example.blog_app;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam; 

@Controller
public class BlogController {

    private final BlogRepository blogRepository;

    public BlogController(BlogRepository blogRepository) {
        this.blogRepository = blogRepository;
    }

    // ホーム画面
    @GetMapping("/home") 
    public String showHome(Model model) {
        var blogList = blogRepository.findAll();
        model.addAttribute("blogs", blogList); 
        return "home"; 
    }

    @GetMapping("/detail/{id}")
    public String showDetail(@PathVariable("id") Integer id, Model model) {
        var blogData = blogRepository.findById(id).orElse(null);
        model.addAttribute("blog", blogData);
        return "ohu"; 
    }

    // 投稿画面を表示
    @GetMapping("/push")
    public String showPushForm() {
        return "push"; 
    }

    // 保存処理
    @PostMapping("/create")
    public String createBlog(@RequestParam("title") String title, @RequestParam("hon") String hon) {
        blogRepository.save(title, hon);
        return "redirect:/home"; 
    }

    // 削除処理
    @PostMapping("/delete/{id}")
    public String deleteBlog(@PathVariable("id") Integer id) {
        blogRepository.deleteById(id);
        return "redirect:/home"; 
    }
}