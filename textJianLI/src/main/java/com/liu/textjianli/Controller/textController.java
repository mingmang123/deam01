package com.liu.textjianli.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping()
public class textController {
    @GetMapping("/Hello")
    public String HelloWorld(){
        return "Hello World";
    }



}
