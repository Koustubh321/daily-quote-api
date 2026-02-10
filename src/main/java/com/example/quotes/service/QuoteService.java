package com.example.quotes.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Random;
import com.example.quotes.model.Quote;
import com.example.quotes.repository.QuoteRepository;

@Service
public class QuoteService {

    private final QuoteRepository repository;

    public QuoteService(QuoteRepository repository) {
        this.repository = repository;
    }

    public Quote addQuote(Quote quote) {
        return repository.save(quote);
    }

    public List<Quote> getAllQuotes() {
        return repository.findAll();
    }

    public Quote getRandomQuote() {
        List<Quote> quotes = repository.findAll();
        if (quotes.isEmpty()) return null;
        Random random = new Random();
        return quotes.get(random.nextInt(quotes.size()));
    }

    public void deleteQuote(Long id) {
        repository.deleteById(id);
    }
}
