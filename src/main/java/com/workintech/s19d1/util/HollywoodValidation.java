package com.workintech.s19d1.util;

import com.workintech.s19d1.exceptions.ApiException;
import org.springframework.http.HttpStatus;

public class HollywoodValidation {

    // ID kontrolü için genel yardımcı metot
    public static void checkId(Long id) {
        if (id == null || id < 0) {
            throw new ApiException("ID cannot be null or less than zero: " + id, HttpStatus.BAD_REQUEST);
        }
    }

    // Nesne null kontrolü (örneğin film bulunamadığında kullanılır)
    public static void checkMovieExistence(Object movie, Long id) {
        if (movie == null) {
            throw new ApiException("Movie with given id not found: " + id, HttpStatus.NOT_FOUND);
        }
    }

    // Aktör null kontrolü
    public static void checkActorExistence(Object actor, Long id) {
        if (actor == null) {
            throw new ApiException("Actor with given id not found: " + id, HttpStatus.NOT_FOUND);
        }
    }
}