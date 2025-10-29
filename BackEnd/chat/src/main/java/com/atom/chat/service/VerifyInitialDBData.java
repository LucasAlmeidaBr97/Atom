package com.atom.chat.service;

import com.atom.chat.model.Plugin;
import com.atom.chat.model.Signature;
import com.atom.chat.model.UserPlugin;
import com.atom.chat.model.Users;
import com.atom.chat.model.enums.Status;
import com.atom.chat.model.enums.TypeSignature;
import com.atom.chat.repository.PluginRepository;
import com.atom.chat.repository.SignatureRepository;
import com.atom.chat.repository.UserPluginRepository;
import com.atom.chat.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class VerifyInitialDBData implements CommandLineRunner {

    @Autowired
    private UsersRepository usersRepository;
    @Autowired
    private SignatureService signatureService;
    @Autowired
    private PluginRepository pluginRepository;
    @Autowired
    private SignatureRepository signatureRepository;
    @Autowired
    private UserPluginRepository userPluginRepository;

    private final String DEFAULT_USER_EMAIL = "user@atom.com";
    private final String DEFAULT_USER_PASSWORD = "12345";

    private final String DEFAULT_PLUGIN_NAME_1 = "Persona: Natural da Bahia BA";
    private final String DEFAULT_PLUGIN_NAME_2 = "Persona: Natural do Rio de Janeiro RJ";
    private final String DEFAULT_PLUGIN_NAME_3 = "Persona: Natural de Minas Gerais MG";
    private final String DEFAULT_PLUGIN_NAME_4 = "Persona: Natural de Rio Grande so Sul RS";
    private final double DEFAULT_PLUGIN_PRICE = 10.00;
    private final String DEFAULT_PLUGIN_COMMAND_START = "Para ativar o plugin durante a conversa, diga: 'quero falar com o ";

    @Override
    public void run(String... args) throws Exception {

        boolean plugin1 = pluginRepository.existsByName(DEFAULT_PLUGIN_NAME_1);
        if (!plugin1) this.createDefaultPlugin1();

        boolean plugin2 = pluginRepository.existsByName(DEFAULT_PLUGIN_NAME_2);
        if (!plugin2) this.createDefaultPlugin2();

        boolean plugin3 = pluginRepository.existsByName(DEFAULT_PLUGIN_NAME_3);
        if (!plugin3) this.createDefaultPlugin3();

        boolean plugin4 = pluginRepository.existsByName(DEFAULT_PLUGIN_NAME_4);
        if (!plugin4) this.createDefaultPlugin4();

        boolean user = usersRepository.existsByEmail(DEFAULT_USER_EMAIL);
        if (!user) this.createDefaultUser();

    }

    private void createDefaultPlugin1() {

        Plugin plugin = getPlugin(DEFAULT_PLUGIN_NAME_1,"/assets/atom-baiano.png", (DEFAULT_PLUGIN_COMMAND_START+"baiano'"));

        pluginRepository.save(plugin);
        System.out.println("Plugin padrão 1 criado!");

    }

    private void createDefaultPlugin2() {

        Plugin plugin = getPlugin(DEFAULT_PLUGIN_NAME_2,"/assets/atom-carioca.png", (DEFAULT_PLUGIN_COMMAND_START+"carioca'"));

        pluginRepository.save(plugin);
        System.out.println("Plugin padrão 2 criado!");

    }

    private void createDefaultPlugin3() {

        Plugin plugin = getPlugin(DEFAULT_PLUGIN_NAME_3,"/assets/atom-mineiro.png", (DEFAULT_PLUGIN_COMMAND_START+"mineiro'"));

        pluginRepository.save(plugin);
        System.out.println("Plugin padrão 3 criado!");

    }

    private void createDefaultPlugin4() {

        Plugin plugin = getPlugin(DEFAULT_PLUGIN_NAME_4, "/assets/atom-gaucho.png", (DEFAULT_PLUGIN_COMMAND_START+"gaucho'"));

        pluginRepository.save(plugin);
        System.out.println("Plugin padrão 4 criado!");

    }

    private Plugin getPlugin(String name, String localImage, String commandActivate){
        return new Plugin(
                name,
                Status.ACTIVE,
                DEFAULT_PLUGIN_PRICE,
                localImage,
                commandActivate
        );
    }

    private void createDefaultUser() {

        Users user = new Users(
                "Usuario Atom Bot",
                DEFAULT_USER_EMAIL,
                new BCryptPasswordEncoder().encode(DEFAULT_USER_PASSWORD)
        );
        Users newUser = usersRepository.save(user);

        this.createNewSubscription(newUser.getEmail());

        System.out.println("Usuario padrão criado!");
    }

    private void createNewSubscription(String email) {

        Users user = usersRepository.findByEmailAndStatus(email, Status.ACTIVE);

        if (user == null) {
            System.out.println("Usuario padrao nao encontrado.");
            return;
        }

        Signature signature = new Signature(
                user,
                LocalDate.now(),
                LocalDate.now(),
                LocalDate.now().plusYears(100),
                Status.ACTIVE,
                TypeSignature.COMMON
        );

        Signature newSignature = signatureRepository.save(signature);

        user.setSignature(newSignature);
        Users newUser = usersRepository.save(user);

        this.assignPremiumUserPlugin(newUser);
    }

    private void assignPremiumUserPlugin(Users user){

        try {
            List<Plugin> plugins = pluginRepository.findAllByStatus(Status.ACTIVE);

            plugins.forEach(plugin -> {
                UserPlugin userPlugin = new UserPlugin(
                        user,
                        plugin,
                        LocalDate.now(),
                        LocalDate.now(),
                        LocalDate.now().plusYears(100),
                        Status.ACTIVE,
                        false
                );

                userPluginRepository.save(userPlugin);
            });
        } catch (Exception err) {
            System.out.println("\n \n Erro ao adicionar plugins ao usuário premium.");
            System.out.println(err.getMessage());
        }

        System.out.println("Plugins linkados com usuário padrão Premium com sucesso.");
    }

}
