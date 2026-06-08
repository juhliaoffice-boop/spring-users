package org.example.users.service;

import org.springframework.http.HttpStatus;
import org.springframework.web.client.HttpClientErrorException;

import java.time.LocalDate;

public class UserService {
    public void validateAge(LocalDate doB){
        boolean over18 = doB != null && !doB.plusYears(18).isAfter(LocalDate.now());
        if(!over18){
            throw new HttpClientErrorException(HttpStatus.FORBIDDEN); //403
        }
    }

    public void validateDuplicateUsername(String username){
        //            throw new HttpClientErrorException(HttpStatus.CONFLICT); //409

    }
}

