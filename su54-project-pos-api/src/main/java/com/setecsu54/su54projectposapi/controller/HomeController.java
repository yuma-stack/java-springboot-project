package com.setecsu54.su54projectposapi.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class HomeController {
    @GetMapping("/home/v1/")
     public  String home(){
         return "welcome to API";
     }
     @GetMapping("/home/v1/{id}")
    public  String findById(@PathVariable int id){

        return "Id:"+id;
     }
     @PostMapping("/home/v1")
     public String createItem(@RequestParam("name")String name){
        return "Name:"+name;
     }
     @DeleteMapping("/home/v1/{id}")
     public  String deleteItem(@PathVariable int id){
        return "Id:"+id;
     }
     @PutMapping("/home/v1/{id}")
     public String updateItem(@PathVariable int id){
        return "Id:"+id;
     }
}
