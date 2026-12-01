package com.studentmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping
public class DashboardController
{
    @GetMapping("api/index")
    public String dashboard()
    {
        return "index";
    }
}
