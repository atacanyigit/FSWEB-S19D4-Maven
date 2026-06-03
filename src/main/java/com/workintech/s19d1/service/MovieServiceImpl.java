package com.workintech.s19d1.service;

import com.workintech.s19d1.dao.MovieDao;
import com.workintech.s19d1.entity.Movie;
import com.workintech.s19d1.exceptions.ApiException; // Oluşturduğumuz custom exception
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieServiceImpl implements MovieService {

    private final MovieDao movieDao;

    @Autowired
    public MovieServiceImpl(MovieDao movieDao) {
        this.movieDao = movieDao;
    }

    @Override
    public List<Movie> findAll() {
        return movieDao.findAll();
    }

    @Override
    public Movie save(Movie movie) {
        return movieDao.save(movie);
    }

    @Override
    public Movie delete(long id) {
        Movie movie = findById(id); // Daha önce yazdığımız findById'yi kullanmak daha temizdir
        movieDao.delete(movie);
        return movie;
    }

    @Override
    public Movie findById(long id) {
        return movieDao.findById(id)
                .orElseThrow(() -> new ApiException("Movie is not found with id: " + id, HttpStatus.NOT_FOUND));
    }
}