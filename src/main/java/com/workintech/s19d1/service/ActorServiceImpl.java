package com.workintech.s19d1.service;

import com.workintech.s19d1.dao.ActorDao;
import com.workintech.s19d1.entity.Actor;
import com.workintech.s19d1.exceptions.ApiException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ActorServiceImpl implements ActorService {

    private final ActorDao actorDao;

    @Autowired
    public ActorServiceImpl(ActorDao actorDao) {
        this.actorDao = actorDao;
    }

    @Override
    public List<Actor> findAll() {
        return actorDao.findAll();
    }

    @Override
    public Actor findById(long id) {
        return actorDao.findById(id)
                .orElseThrow(() -> new ApiException("actor is not found with id: " + id, HttpStatus.NOT_FOUND));
    }

    @Override
    public Actor save(Actor actor) {
        return actorDao.save(actor);
    }

    @Override
    public void delete(Actor actor) {
        actorDao.delete(actor);
    }
}