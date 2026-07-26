package com.example.baseball.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.baseball.service.GameService;

@Controller
@RequestMapping("/baseball")
public class StartupController {

    private final GameService gameService;

    public StartupController(
            GameService gameService) {

        this.gameService = gameService;
    }

    @GetMapping
    public String start(Model model) {

        model.addAttribute(
                "hasSavedGame",
                gameService.hasSavedGame());

        model.addAttribute(
                "pastPlayerResults",
                gameService.getPastPlayerResults());

        return "baseball/start";
    }
}