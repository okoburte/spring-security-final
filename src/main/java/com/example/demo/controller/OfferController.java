package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/offer")
public class OfferController {
    @GetMapping("/list")
    public String listOffers() {
        return "Hello list";
    }

    @PostMapping("/create")
    public String createOffer() {
        return "Hello create";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteOffer(@PathVariable Integer id) {
        // faire un offerService.deleteOffer(id) qui verifie soit que le role de l'user est admin soit si le role est user que l'offre a été créé par l'utilisateur
        return "Hello delete";
    }
}
