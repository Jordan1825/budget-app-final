package org.example.budgetappfinal.service.User;

import org.example.budgetappfinal.model.PocketBook;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserService {
    private Map<String, PocketBook> books = new ConcurrentHashMap<>();
        public PocketBook User(String user) {
            return books.computeIfAbsent(user, name -> new PocketBook());
        }
    };


