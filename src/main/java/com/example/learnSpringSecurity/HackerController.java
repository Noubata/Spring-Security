package com.example.learnSpringSecurity;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class HackerController {

    private List<Hacker> hackers = new ArrayList<>(List.of(
            new Hacker(1L, "beny", "lui")
    ));

    @GetMapping("hackers")
    public List<Hacker> getHackers() {
        return hackers;
    }

    @GetMapping("csrf-token")
    public CsrfToken getToken(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");
    }
    @PostMapping("student")
    public Hacker addHacker(@RequestBody Hacker hacker) {
        hackers.add(hacker);
        return hacker;
    }
}
