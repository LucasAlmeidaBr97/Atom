package com.atom.chat.controller;

import com.atom.chat.infra.security.Authorization;
import com.atom.chat.infra.security.TokenService;
import com.atom.chat.model.Users;
import com.atom.chat.model.record.Auth;
import com.atom.chat.model.record.Login;
import com.atom.chat.service.UsersService;
import com.atom.chat.service.responseBuilder.ResponseBuilder;
import com.auth0.jwt.exceptions.TokenExpiredException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
@CrossOrigin(allowedHeaders = "*", origins = "*")
public class AuthenticationController {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private TokenService tokenService;
    @Autowired
    private Authorization authorization;
    @Autowired
    private ResponseBuilder responseBuilder;
    @Autowired
    private UsersService usersService;



    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Login login) {
        try{
            var usernamePassword = new UsernamePasswordAuthenticationToken(
                    login.email(),
                    login.senha()
            );

            var auth = this.authenticationManager.authenticate(usernamePassword);
            String authority = auth.getAuthorities().toArray()[0].toString();

            var token = tokenService.generateToken((Users) auth.getPrincipal());

            Long id = ((Users) auth.getPrincipal()).getId();
            String nome = ((Users) auth.getPrincipal()).getNome();

            Auth userAuthorized = new Auth(token, nome, id);

            return ResponseEntity.ok(userAuthorized);

        } catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.UNAUTHORIZED);
        }
    }



    @PostMapping("/signup")
    @CrossOrigin(origins = "*", allowedHeaders = "*")

    public ResponseEntity<?> createUser(@RequestBody Users user){

        String errors = checkUserObj(user);

        if (!errors.isEmpty()) return responseBuilder.build(errors, HttpStatus.BAD_REQUEST);

        return usersService.add(user);

    }

    private String checkUserObj(Users user) {
        String firstWords = "Os seguinte itens são nulos ou vazios: ";
        String errors = "";

        if (user.getNome().isBlank()){
            errors += "Nome, ";
        }
        if (user.getEmail().isBlank()){
            errors += "Email, ";
        }
        if (user.getSenha().isBlank()){
            errors += "Senha, ";
        }

        if (!errors.isEmpty()) {
            errors = firstWords + errors;
        }

        return errors;
    }

    @GetMapping("/validate-token")
    public ResponseEntity<?> validadeToken(@RequestParam(name = "token") String token) {
        try {
            String resp = tokenService.validateToken(token);
            boolean valid = resp !=null && !resp.isEmpty();
            Message message = new Message(valid);
            return ResponseEntity.ok(message);
        } catch (TokenExpiredException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Token expirado");
        }
    }
    

    class Message {
    private String message;
    private boolean valid;

    public Message(boolean valid) {
        this.valid = valid;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    @Override
    public String toString() {
        return "Message{" +
                "message='" + message + '\'' +
                ", valid=" + valid +
                '}';
    }
}
}
