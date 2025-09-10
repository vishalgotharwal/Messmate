package com.example.Messmate.Controller;


import com.example.Messmate.Service.GetUserCountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/get")
public class getUserrecord {
@Autowired
    GetUserCountService getUserCountService ;
    @GetMapping("/Userdetails")
    public Integer Count () {
return  getUserCountService.UserCount() ;
    }

}
