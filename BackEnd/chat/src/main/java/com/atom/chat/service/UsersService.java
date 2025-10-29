package com.atom.chat.service;

import com.atom.chat.model.Users;
import com.atom.chat.model.dto.UserDTO;
import com.atom.chat.model.enums.Status;
import com.atom.chat.repository.UsersRepository;
import com.atom.chat.service.responseBuilder.ResponseBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsersService {

    @Autowired
    private ResponseBuilder responseBuilder;
    @Autowired
    private UsersRepository usersRepository;


    public ResponseEntity<?> add(Users user) {

        boolean exists = usersRepository.existsByEmail(user.getEmail());

        if (exists) return responseBuilder.build("Já existe usuário com esse email.", HttpStatus.UNAUTHORIZED);

        user.setSenha(new BCryptPasswordEncoder().encode(user.getSenha()));
        user.setStatus(Status.ACTIVE);

        Users newUser = usersRepository.save(user);
        UserDTO dto = new UserDTO(
                newUser.getId(),
                newUser.getNome(),
                newUser.getEmail()
        );

        return responseBuilder.build(dto, HttpStatus.CREATED);

    }
}
