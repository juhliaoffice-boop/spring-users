package org.example.users.service;

import org.example.users.model.User;
import org.example.users.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.HttpClientErrorException;

import java.time.LocalDate;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getUsers(@RequestParam(defaultValue = "false") Boolean withCreditCard) {
        List<User> users = userRepository.findAll();
        System.out.println("users size: " + users.size());

        if (withCreditCard == null) return users;

        if (withCreditCard) {
            return users.stream()
                    .filter(u ->
                            u.getCreditCard() != null &&
                                    !u.getCreditCard().isBlank())
                    .toList();
        }

        return users.stream()
                .filter(u ->
                        u.getCreditCard() == null ||
                                u.getCreditCard().isBlank())
                .toList();
    }

    public User createUser(User user) {
        validateDoB(user.getDoB());
        validateDuplicateUsername(user.getUsername());
        return userRepository.save(user);
    }

    public void validateDoB(LocalDate doB) {
        boolean over18 = doB != null && !doB.plusYears(18).isAfter(LocalDate.now());
        if (!over18) {
            throw new HttpClientErrorException(HttpStatus.FORBIDDEN, "User has to be over 18."); //403
        }
    }

    public void validateDuplicateUsername(String username) {
        //            throw new HttpClientErrorException(HttpStatus.CONFLICT); //409
        if (userRepository.existsByUsername(username)) {
            throw new HttpClientErrorException(HttpStatus.CONFLICT, "Username already in use");
        }

    }
}