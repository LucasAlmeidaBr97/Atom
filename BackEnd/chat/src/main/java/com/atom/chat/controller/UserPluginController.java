package com.atom.chat.controller;

import com.atom.chat.service.UserPluginService;
import com.atom.chat.service.responseBuilder.ResponseBuilder;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user-plugin")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@PreAuthorize("hasRole('ADMIN')")
public class UserPluginController {

    @Autowired
    private ResponseBuilder responseBuilder;
    @Autowired
    private UserPluginService userPluginService;

    @PostMapping("/assign-user-plugin/{idUser}/{idPlugin}")
    public ResponseEntity<?> assignUserPlugin(
            @PathVariable("idUser") Long idUser,
            @PathVariable("idPlugin") Long idPlugin,
            Authentication authentication
    ) {
        if (idUser == null) {
            return responseBuilder.build("IdUser não pode ser nulo.", HttpStatus.BAD_REQUEST);
        }
        if (idPlugin == null) {
            return responseBuilder.build("IdPlugin não pode ser nulo.", HttpStatus.BAD_REQUEST);
        }

        return userPluginService.assignUserPlugin(idUser, idPlugin, authentication);
    }

    @PostMapping("/is-valid-plugin/{idUserPlugin}")
    public ResponseEntity<?> isValidPlugin(@PathVariable("idUserPlugin") Long idUserPlugin) {

        if (idUserPlugin == null) {
            return responseBuilder.build("idUserPlugin não pode ser nulo.", HttpStatus.BAD_REQUEST);
        }

        return userPluginService.validPlugin(idUserPlugin);

    }

    @PutMapping("/renew-expiration-date/{idUserPlugin}")
    public ResponseEntity<?> renewExpirationDate(@PathVariable("idUserPlugin") Long idUserPlugin) {

        if (idUserPlugin == null) {
            return responseBuilder.build("idUserPlugin não pode ser nulo.", HttpStatus.BAD_REQUEST);
        }

        return userPluginService.renewExpirationDate(idUserPlugin);

    }

    @PutMapping("/inactive-assign-user-plugin/{idUserPlugin}")
    public ResponseEntity<?> inactiveUserPlugin(@PathVariable("idUserPlugin") Long idUserPlugin) {
        if (idUserPlugin == null) {
            return responseBuilder.build("idUserPlugin não pode ser nulo.", HttpStatus.BAD_REQUEST);
        }

        return userPluginService.inactiveUserPlugin(idUserPlugin);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPluginsByUser(@PathVariable Long id) {
        if (id == null)
            return responseBuilder.build("idUser não pode ser nulo.", HttpStatus.BAD_REQUEST);


        return userPluginService.getPluginsByUser(id);
    
    }

    @PutMapping("/enable/{idPlugin}/{idUser}")
    public ResponseEntity<?> enablePlugin(
            @PathVariable("idPlugin") Long idPlugin,
            @PathVariable("idUser") Long idUser){
        return userPluginService.togglePluginEnabled(idUser, idPlugin);
    }


}
