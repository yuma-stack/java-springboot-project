package com.setecsu54.su54projectposapi.controller;

import com.setecsu54.su54projectposapi.models.Category;
import com.setecsu54.su54projectposapi.services.CategoryService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.function.EntityResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/category/")
public class CategoryController {
    @Autowired
        final private CategoryService categoryService;
        public CategoryController(CategoryService categoryService) {
            this.categoryService = categoryService;
    }
    @GetMapping("")
    public ResponseEntity<?> getCategoryAll()
    {
            var categories=this.categoryService.getCategoryAll();
            return new ResponseEntity<>(categories,HttpStatus.OK);
    }
    @GetMapping("/findByName")
    public ResponseEntity<?> findByName(@RequestParam("name") String name)
    {
        var categories=this.categoryService.findByNameContainingIgnoreCase(name);
        return new ResponseEntity<>(categories,HttpStatus.OK);
    }
    @GetMapping("{id}")
    public  ResponseEntity<?>findCategoryById(@PathVariable int id){
            var category=this.categoryService.findCategoryById(id);
            return new ResponseEntity<>(category,HttpStatus.OK);
    }
    @PostMapping("")
    public ResponseEntity<?> createCategory(@RequestBody Category category){
        var category1 = this.categoryService.createCategory(category);
        Map<String,Object> response=new HashMap<String, Object>();
        response.put("message","Category created successfully");
        response.put("data",category1);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }
    @DeleteMapping("{id}")
    public  ResponseEntity<?>deleteById(@PathVariable int id){
        this.categoryService.deleteById(id);
        Map<String, Object> response=new HashMap<String, Object>();
        response.put("message","Category deleted successfully");
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
    @PutMapping("{id}")
    public  ResponseEntity<?>updateById(@PathVariable int id,@RequestBody
    Category category){
        this.categoryService.updateById(id,category);
        Map<String, Object> response=new HashMap<String, Object>();
        response.put("message","Category update successfully");
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
    @GetMapping("/page1")
        public ResponseEntity<?> paginated(@RequestParam(
        defaultValue = "0")int page,@RequestParam(defaultValue = "10")int size){
        var categories=this.categoryService.paginated(page,size);
        return new  ResponseEntity<>(categories,HttpStatus.OK);
    }
    @GetMapping("/searchByNames")
    public ResponseEntity<?> findByName(String name,@RequestParam (defaultValue = "0")
    int page, @RequestParam(defaultValue = "10")int size){
             var categories=this.categoryService.findByName(name,page,size);
            return new  ResponseEntity<>(categories,HttpStatus.OK);
    }
}
