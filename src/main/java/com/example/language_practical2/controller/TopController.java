package com.example.language_practical2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TopController {

  @GetMapping("/")
  public String top() {
    return "top";
  }
}