package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.nt.entity.Movie;
import com.nt.repository.IMovieRepo;

@Service
public class MovieMgmtServiceImpl implements IMovieMgmtService {

    @Autowired
    private IMovieRepo repo;

    @Override
    public String registerMovie(Movie movie) {
        Movie saved = repo.save(movie);
        return "Movie registered with id: " + saved.getMid();
    }
}
