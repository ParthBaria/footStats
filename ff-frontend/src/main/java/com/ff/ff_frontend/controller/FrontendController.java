package com.ff.ff_frontend.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Controller
public class FrontendController {
    String BackEnd="";

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/match")
    public String match(@RequestParam String matchId, Model model) {
        String apiUrl =BackEnd  + matchId;

        RestTemplate restTemplate = new RestTemplate();
        @SuppressWarnings("unchecked")
        Map<String, Object> response = restTemplate.getForObject(apiUrl, Map.class);

        model.addAttribute("matchData", response);
        return "match";
    }
}