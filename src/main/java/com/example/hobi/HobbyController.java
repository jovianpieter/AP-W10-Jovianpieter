package com.example.hobi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

@Controller
public class HobbyController {
    @GetMapping("/Hobby")
    public String hobi(Model model){
        Hobby hobisaya = new Hobby("Main game");
        model.addAttribute("datahobi", hobisaya);
        return "main";
    }
}
