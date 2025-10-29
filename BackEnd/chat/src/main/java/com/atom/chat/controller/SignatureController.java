package com.atom.chat.controller;

import com.atom.chat.model.enums.TypeSignature;
import com.atom.chat.service.SignatureService;
import com.atom.chat.service.responseBuilder.ResponseBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/signature")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class SignatureController {

    @Autowired
    private ResponseBuilder responseBuilder;
    @Autowired
    private SignatureService signatureService;

    @PostMapping("/subscribe/{emailUser}/{typeSignature}")
    public ResponseEntity<?> createNewSubscription(
            @PathVariable("emailUser") String emailUser,
            @PathVariable("typeSignature") TypeSignature typeSignature) {

        if (emailUser == null)
            return responseBuilder.build("Email do usuario não pode ser nulo.", HttpStatus.BAD_REQUEST);
        if (typeSignature == null)
            return responseBuilder.build("Tipo de assinatura não pode ser nulo.", HttpStatus.BAD_REQUEST);

        return signatureService.createNewSubscription(emailUser, typeSignature);

    }

    @PutMapping("/update-type/{emailUser}/{typeSignature}")
    public ResponseEntity<?> updateSignatureType(
            @PathVariable("emailUser") String emailUser,
            @PathVariable("typeSignature") TypeSignature typeSignature) {

        if (emailUser == null)
            return responseBuilder.build("Email do usuario não pode ser nulo.", HttpStatus.BAD_REQUEST);
        if (typeSignature == null)
            return responseBuilder.build("Tipo de assinatura não pode ser nulo.", HttpStatus.BAD_REQUEST);

        return signatureService.updateSignatureType(emailUser, typeSignature);

    }

    @GetMapping("/valid-signature/{emailUser}")
    public ResponseEntity<?> isValidSignature(@PathVariable("emailUser") String emailUser) {

        if (emailUser == null)
            return responseBuilder.build("Email do usuario não pode ser nulo.", HttpStatus.BAD_REQUEST);

        return signatureService.isValidSignature(emailUser);

    }

    @PutMapping("/renew-signature/{emailUser}")
    public ResponseEntity<?> renewSignatureExpirationDate(@PathVariable("emailUser") String emailUser) {

        if (emailUser == null)
            return responseBuilder.build("Email do usuario não pode ser nulo.", HttpStatus.BAD_REQUEST);

        return signatureService.renewSignatureExpirationDate(emailUser);

    }

    @GetMapping("/get-signature/{emailUser}")
    public ResponseEntity<?> getUserSignature(@PathVariable("emailUser") String emailUser) {
        if (emailUser == null)
            return responseBuilder.build("Email do usuário não pode ser nulo.", HttpStatus.BAD_REQUEST);

        return signatureService.getUserSignature(emailUser);
    }

}
