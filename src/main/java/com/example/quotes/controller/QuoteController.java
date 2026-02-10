package com.example.quotes.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.quotes.model.Quote;
import com.example.quotes.service.QuoteService;

@RestController
@RequestMapping("/api/quotes")
public class QuoteController {

    private final QuoteService service;

    public QuoteController(QuoteService service) {
        this.service = service;
    }

    @PostMapping
    public Quote addQuote(@RequestBody Quote quote) {
        return service.addQuote(quote);
    }

    @GetMapping
    public List<Quote> getAll() {
        return service.getAllQuotes();
    }

    @GetMapping("/random")
    public Quote getRandom() {
        return service.getRandomQuote();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteQuote(id);
    }
}
