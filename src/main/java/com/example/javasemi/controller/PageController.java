package com.example.javasemi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/charts")
    public String chartsPage() {
        return "charts"; // This will resolve to src/main/resources/templates/charts.html
    }
}
