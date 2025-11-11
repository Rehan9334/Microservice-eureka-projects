package com.nt.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.Movie;
import com.nt.service.IMovieMgmtService;

@Component
public class CrudRepoTestRunner implements CommandLineRunner {

    @Autowired
    private IMovieMgmtService service;

    @Override
    public void run(String... args) throws Exception {
        Movie m = new Movie();
        m.setMname("Jawan");
        m.setRating(9.5f);
        m.setYear("2023");

        System.out.println("Before saving: " + m);
        String result = service.registerMovie(m);
        System.out.println(result);
    }
}