package com.atom.chat.service;

import com.atom.chat.model.Plugin;
import com.atom.chat.model.UserPlugin;
import com.atom.chat.model.Users;
import com.atom.chat.model.dto.UserPluginDTO;
import com.atom.chat.model.enums.Status;
import com.atom.chat.repository.PluginRepository;
import com.atom.chat.repository.UserPluginRepository;
import com.atom.chat.repository.UsersRepository;
import com.atom.chat.service.responseBuilder.ResponseBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class UserPluginService {

    @Autowired
    private ResponseBuilder responseBuilder;
    @Autowired
    private UserPluginRepository userPluginRepository;
    @Autowired
    private UsersRepository usersRepository;
    @Autowired
    private PluginRepository pluginRepository;
    @Autowired
    private ConfirmSignatureActive confirmSignatureActive;

    public ResponseEntity<?> assignUserPlugin(Long idUser, Long idPlugin, Authentication authentication) {

        boolean assingn = confirmSignatureActive.verify();
        if (!assingn)
            return responseBuilder.build(
                    "Você não tem uma assinatura ativa, por favor, assine ou entre em contato com o suporte.",
                    HttpStatus.UNAUTHORIZED);

        Plugin plugin = pluginRepository.findByIdAndStatus(idPlugin, Status.ACTIVE);
        Users user = usersRepository.findByIdAndStatus(idUser, Status.ACTIVE);

        if (plugin == null)
            return responseBuilder.build("Plugin não encontrado.", HttpStatus.BAD_REQUEST);
        if (user == null)
            return responseBuilder.build("Usuário não encontrado.", HttpStatus.BAD_REQUEST);

        UserPlugin userPluginExists = userPluginRepository.findByUserIdAndPluginId(idUser, idPlugin);
        if (userPluginExists != null) {
            return this.renewExpirationDate(userPluginExists);
        }

        if (plugin.getName().toLowerCase().contains("persona"))
            this.disablePersonaPlugins(user);

        UserPlugin userPlugin = new UserPlugin(
                user,
                plugin,
                LocalDate.now(),
                LocalDate.now(),
                LocalDate.now().plusMonths(1),
                Status.ACTIVE);
        userPluginRepository.save(userPlugin);

        return responseBuilder.build(HttpStatus.OK);
    }

    public void disablePersonaPlugins(Users user) {

        List<UserPlugin> userPluginList = userPluginRepository.findByUserEmail(user.getEmail());

        userPluginList.forEach(userPlugin -> {
            userPlugin.setEnabled(false);

            userPluginRepository.save(userPlugin);
        });

    }

    //

    public ResponseEntity<?> assignPremiumUserPlugin(Users user) {

        try {
            List<UserPlugin> userPluginList = userPluginRepository.findByUserEmail(user.getEmail());
            List<Plugin> allPlugins = pluginRepository.findAllByStatus(Status.ACTIVE);

            List<Plugin> pluginsAlreadyInUse = getPluginsAlreadyInUse(userPluginList);

            allPlugins.forEach(plugin -> {
                if (!pluginsAlreadyInUse.contains(plugin)) {
                    UserPlugin userPlugin = new UserPlugin(
                            user,
                            plugin,
                            LocalDate.now(),
                            LocalDate.now(),
                            LocalDate.now().plusMonths(1),
                            Status.ACTIVE);
                    userPluginRepository.save(userPlugin);
                }
            });

            userPluginList.forEach(userPlugin -> {
                userPlugin.setStatus(Status.ACTIVE);
                userPlugin.setRenewalDate(LocalDate.now());
                userPlugin.setExpirationDate(LocalDate.now().plusMonths(1));
                userPlugin.setEnabled(true);
                userPluginRepository.save(userPlugin);
            });

            this.disablePersonaPlugins(user);

        } catch (Exception err) {
            System.out.println(err.getMessage());
            return responseBuilder.build("Erro ao adicionar plugins ao usuário premium. " + err.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "Plugins atribuídos ao usuário premium com sucesso"));
    }

    private List<Plugin> getPluginsAlreadyInUse(List<UserPlugin> userPluginsInUse) {
        List<Plugin> pluginsAlreadyInUse = new ArrayList<>();

        userPluginsInUse.forEach(userPlugins -> {
            pluginsAlreadyInUse.add(userPlugins.getPlugin());
        });

        return pluginsAlreadyInUse;
    }

    //

    public ResponseEntity<?> validPlugin(Long idUserPlugin) {

        UserPlugin userPlugin = userPluginRepository.findByIdAndStatus(idUserPlugin, Status.ACTIVE);

        if (userPlugin == null)
            return responseBuilder.build(false, HttpStatus.OK);

        this.validExpirationDate(userPlugin);

        return responseBuilder.build(userPlugin.isValid(), HttpStatus.OK);

    }

    public ResponseEntity<?> renewExpirationDate(Long idUserPlugin) {

        UserPlugin userPlugin = userPluginRepository.findById(idUserPlugin).orElse(null);

        if (userPlugin == null)
            return responseBuilder.build("User Plugin não localizado ou já desativado.", HttpStatus.NOT_FOUND);

        return this.renewExpirationDate(userPlugin);

    }

    private ResponseEntity<?> renewExpirationDate(UserPlugin userPlugin) {

        if (userPlugin.getPlugin().getName().toLowerCase().contains("persona"))
            this.disablePersonaPlugins(userPlugin.getUser());

        userPlugin.setRenewalDate(LocalDate.now());
        userPlugin.setExpirationDate(LocalDate.now().plusMonths(1));
        userPlugin.setStatus(Status.ACTIVE);
        userPlugin.setEnabled(true);
        userPluginRepository.save(userPlugin);

        return responseBuilder.build(HttpStatus.OK);

    }

    public ResponseEntity<?> renewExpirationDateByUserEmail(String email) {

        List<UserPlugin> userPluginList = userPluginRepository.findByUserEmail(email);

        userPluginList.forEach(userPlugin -> {
            userPlugin.setRenewalDate(LocalDate.now());
            userPlugin.setExpirationDate(LocalDate.now().plusMonths(1));
            userPlugin.setStatus(Status.ACTIVE);
            userPlugin.setEnabled(true);
            userPluginRepository.save(userPlugin);
        });

        return responseBuilder.build("Renovação realizada com sucesso.", HttpStatus.OK);

    }

    public ResponseEntity<?> inactiveUserPlugin(Long id) {
        UserPlugin userPlugin = userPluginRepository.findByIdAndStatus(id, Status.ACTIVE);

        if (userPlugin == null)
            return responseBuilder.build("User Plugin não localizado ou já desativado.", HttpStatus.NOT_FOUND);

        userPlugin.setStatus(Status.INACTIVE);
        userPlugin.setExpirationDate(LocalDate.now().minusDays(1));
        userPlugin.setEnabled(false);
        userPluginRepository.save(userPlugin);

        return responseBuilder.build(HttpStatus.OK);
    }

    public ResponseEntity<?> getPluginsByUser(Long idUser) {
        Users user = usersRepository.findById(idUser).orElse(null);
        if (user == null)
            return responseBuilder.build("Usuário não encontrado.", HttpStatus.NOT_FOUND);

        List<UserPlugin> userPlugins = userPluginRepository.findByUserId(idUser);

        if (userPlugins.isEmpty())
            return responseBuilder.build(new ArrayList<>(), HttpStatus.OK);

        this.validExpirationDate(userPlugins);

        List<UserPluginDTO> results = userPlugins.stream()
                .map(up -> new UserPluginDTO(up.getPlugin(), up.isEnabled(), up.getStatus()))
                .toList();

        return responseBuilder.build(results, HttpStatus.OK);
    }

    public ResponseEntity<?> togglePluginEnabled(Long idUser, Long idPlugin) {
        Plugin plugin = pluginRepository.findByIdAndStatus(idPlugin, Status.ACTIVE);
        Users user = usersRepository.findByIdAndStatus(idUser, Status.ACTIVE);

        if (plugin == null)
            return responseBuilder.build("Plugin não encontrado.", HttpStatus.BAD_REQUEST);
        if (user == null)
            return responseBuilder.build("Usuário não encontrado.", HttpStatus.BAD_REQUEST);

        UserPlugin userPlugin = userPluginRepository.findByUserIdAndPluginId(idUser, idPlugin);

        if (userPlugin == null)
            return responseBuilder.build("Associação entre usuário e plugin não encontrada.", HttpStatus.NOT_FOUND);

        if (userPlugin.getStatus().equals(Status.INACTIVE)) {
            if (userPlugin.isValid())
                return responseBuilder.build("Validade do plugin expirado, por favor renove a assinatura do plugin",
                        HttpStatus.NOT_ACCEPTABLE);
            else
                return responseBuilder.build(
                        "Plugin inativo. por favor, entre em contato com o suporte para maiores informações.",
                        HttpStatus.BAD_GATEWAY);
        }

        boolean saveStateEnable = userPlugin.isEnabled();

        if (userPlugin.getPlugin().getName().toLowerCase().contains("persona"))
            this.disablePersonaPlugins(user);

        // Inverte o status atual
        userPlugin.setEnabled(!saveStateEnable);
        userPluginRepository.save(userPlugin);

        String statusMsg = userPlugin.isEnabled() ? "ativado" : "desativado";
        return responseBuilder.build("Plugin " + statusMsg + " com sucesso!", HttpStatus.OK);

    }

    private void validExpirationDate(List<UserPlugin> userPlugins) {
        userPlugins.forEach(this::validExpirationDate);
    }

    private void validExpirationDate(UserPlugin userPlugin) {

        if (userPlugin.isValid())
            return;

        userPlugin.setEnabled(false);
        userPlugin.setStatus(Status.INACTIVE);

        userPluginRepository.save(userPlugin);
    }

    public void enableUserPLugin(UserPlugin userPlugin) {
        userPlugin.setEnabled(true);

        userPluginRepository.save(userPlugin);
    }

}
