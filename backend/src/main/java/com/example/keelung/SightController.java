package com.example.keelung;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SightController {
    private final KeelungSightsCrawler crawler = new KeelungSightsCrawler();

    @GetMapping("/api/sights/{zone}")
    public Sight[] getSights(@PathVariable String zone) {
        return crawler.getItems(zone);
    }
}
