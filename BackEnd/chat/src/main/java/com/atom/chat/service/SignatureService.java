package com.atom.chat.service;

import com.atom.chat.model.Signature;
import com.atom.chat.model.Users;
import com.atom.chat.model.enums.Status;
import com.atom.chat.model.enums.TypeSignature;
import com.atom.chat.repository.SignatureRepository;
import com.atom.chat.repository.UserPluginRepository;
import com.atom.chat.repository.UsersRepository;
import com.atom.chat.service.responseBuilder.ResponseBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Map;
import java.util.Optional;

@Service
public class SignatureService {

    @Autowired
    private ResponseBuilder responseBuilder;
    @Autowired
    private UsersRepository usersRepository;
    @Autowired
    private SignatureRepository signatureRepository;
    @Autowired
    private UserPluginService userPluginService;

    public ResponseEntity<?> createNewSubscription(String email, TypeSignature typeSignature) {

        Users user = usersRepository.findByEmailAndStatus(email, Status.ACTIVE);

        if (user == null)
            return responseBuilder.build("Usuário não encontrado.", HttpStatus.NOT_FOUND);

        if (user.getSignature() != null)
            return responseBuilder.build("Usuário já tem uma assinatura, por favor renove-a para continuar.",
                    HttpStatus.FORBIDDEN);

        Signature signature = new Signature(
                user,
                LocalDate.now(),
                LocalDate.now(),
                LocalDate.now().plusMonths(1),
                Status.ACTIVE,
                typeSignature);

        Signature newSignature = signatureRepository.save(signature);

        user.setSignature(newSignature);
        Users newUser = usersRepository.save(user);

        if (typeSignature.equals(TypeSignature.PREMIUM))
            return userPluginService.assignPremiumUserPlugin(newUser);

        return new ResponseEntity<>("{}", HttpStatus.CREATED);

    }

    public ResponseEntity<?> updateSignatureType(String email, TypeSignature typeSignature) {

        Users user = usersRepository.findByEmailAndStatus(email, Status.ACTIVE);

        if (user == null)
            return responseBuilder.build("Usuário não encontrado.", HttpStatus.NOT_FOUND);

        if (user.getSignature() == null)
            return responseBuilder.build("Usuário não possui assinatura.", HttpStatus.BAD_GATEWAY);

        Signature signature = user.getSignature();

        if (signature.getTypeSignature().equals(typeSignature))
            return responseBuilder.build("Usuário já possui assinatura do tipo selecionado.", HttpStatus.UNAUTHORIZED);

        signature.setStatus(Status.ACTIVE);
        signature.setTypeSignature(typeSignature);
        signature.setRenewalDate(LocalDate.now());
        signature.setExpirationDate(
                signature.getExpirationDate().isAfter(LocalDate.now())
                        ? signature.getExpirationDate().plusMonths(1)
                        : LocalDate.now().plusMonths(1));

        signatureRepository.save(signature);

        if (typeSignature.equals(TypeSignature.PREMIUM))
            return userPluginService.assignPremiumUserPlugin(user);

        return ResponseEntity.ok(Map.of("message", "Assinatura atualizada com sucesso"));

    }

    public ResponseEntity<?> isValidSignature(String email) {

        Users user = usersRepository.findByEmailAndStatus(email, Status.ACTIVE);

        if (user == null)
            return responseBuilder.build("Usuário não encontrado.", HttpStatus.NOT_FOUND);

        Signature signature = user.getSignature();

        if (signature == null)
            return responseBuilder.build("Usuário não tem uma assinatura.", HttpStatus.BAD_GATEWAY);

        LocalDate expireDate = signature.getExpirationDate();

        boolean valid = expireDate.isAfter(LocalDate.now());

        if (valid)
            return responseBuilder.build(true, HttpStatus.OK);

        signature.setStatus(Status.INACTIVE);
        signatureRepository.save(signature);

        return responseBuilder.build(false, HttpStatus.OK);

    }

    public ResponseEntity<?> renewSignatureExpirationDate(String email) {

        Users user = usersRepository.findByEmailAndStatus(email, Status.ACTIVE);

        if (user == null)
            return responseBuilder.build("Usuário não encontrado.", HttpStatus.NOT_FOUND);

        Signature signature = user.getSignature();

        if (signature == null)
            return responseBuilder.build("Usuário não possui assinatura.", HttpStatus.BAD_GATEWAY);

        signature.setRenewalDate(LocalDate.now());
        signature.setExpirationDate(LocalDate.now().plusMonths(1));
        signature.setStatus(Status.ACTIVE);

        signatureRepository.save(signature);

        return userPluginService.renewExpirationDateByUserEmail(user.getEmail());

    }

    public ResponseEntity<?> getUserSignature(String emailUser) {

        if (emailUser == null || emailUser.trim().isEmpty()) {
            return responseBuilder.build("Email do usuário não pode ser nulo ou vazio.", HttpStatus.BAD_REQUEST);
        }

        Users user = usersRepository.findByEmailAndStatus(emailUser, Status.ACTIVE);

        if (user == null) {
            return responseBuilder.build("Usuário não encontrado ou inativo.", HttpStatus.NOT_FOUND);
        }

        Signature signature = user.getSignature();

        if (signature == null) {
            return responseBuilder.build("Usuário não possui uma assinatura.", HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(signature, HttpStatus.OK);
    }

}