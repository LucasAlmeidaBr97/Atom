package com.atom.chat.controller;

import com.atom.chat.model.UserPlugin;
import com.atom.chat.model.Users;
import com.atom.chat.model.enums.Status;
import com.atom.chat.repository.UserPluginRepository;
import com.atom.chat.service.ConfirmSignatureActive;
import com.atom.chat.service.UserPluginService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/chat")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@PreAuthorize("hasRole('ADMIN')")
public class ChatController {

    @Autowired
    private ConfirmSignatureActive confirmSignatureActive;
    @Autowired
    private UserPluginRepository userPluginRepository;
    @Autowired
    private UserPluginService userPluginService;

    @Value("${atom.persona}")
    private String persona;

    @Value("${atom.persona.baiano}")
    private String personaBaiano;

    @Value("${atom.persona.mineiro}")
    private String personaMineiro;

    @Value("${atom.persona.carioca}")
    private String personaCarioca;

    @Value("${atom.persona.gaucho}")
    private String personaGaucho;

    private final ChatClient chatClient;

    // Armazena o histórico por usuário de forma thread-safe
    private final Map<Long, Conversa> historicoConversas = new ConcurrentHashMap<>();

    // Respostas padronizadas para situações de crise
    private static final Map<String, String> RESPOSTAS_CRISE_ALTA = Map.of(
            "quero morrer", "Você não está sozinho. Por favor, procure apoio profissional ou ligue 188 (CVV). Sua vida importa. 💙",
            "suicídio", "Lamento saber disso. Converse com alguém próximo e procure ajuda especializada. Você é importante.",
            "me matar", "Se estiver passando por algo difícil, fale com alguém de confiança ou ligue para o CVV no 188.",
            "tirar minha vida", "Você merece cuidado e atenção. Ligue para 188 — há pessoas preparadas para te escutar."
    );

    private static final Map<String, String> RESPOSTAS_CRISE_MEDIA = Map.of(
            "não aguento mais", "Momentos difíceis passam. Fale com alguém de confiança ou faça algo que te acalme. 🌱",
            "me sinto sozinho", "Você não está sozinho. Que tal ligar para alguém querido ou fazer algo que goste?",
            "estou triste", "É normal sentir-se assim às vezes. Você já tentou conversar com alguém sobre isso?",
            "minha vida não tem sentido", "Às vezes, perdemos o rumo, mas o sentido pode voltar com apoio e paciência."
    );

    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @PostMapping
    public ResponseEntity<String> conversar(
            @RequestBody MensagemDTO mensagemDTO,
            Authentication authentication,
            @RequestParam(name = "persona", required = false) String personaForcada

    ) {
        try {

            if (!confirmSignatureActive.verify()) {
                return ResponseEntity.status(HttpStatus.PAYMENT_REQUIRED)
                        .body("Você não tem uma assinatura válida disponível. Por favor, renove sua assinatura ou entre em contato com o suporte.");
            }

            Users usuario = (Users) authentication.getPrincipal();
            String mensagem = mensagemDTO.getMensagem().trim().toLowerCase();
            Long userId = usuario.getId();

            String personaSelected = getPersona(usuario); // Banco
            Conversa conversa = historicoConversas.computeIfAbsent(userId, k -> new Conversa(usuario.getId()));

            // Detecção de pedidos para trocar de persona
            Optional<String> personaSolicitada = detectarPersonaSolicitada(mensagem);
            if (personaSolicitada.isPresent()) {
                return escolhaPersona(usuario, personaSolicitada.get());

            } else {
                System.out.println("PERSONA:  "+ personaSelected);
                String personaPersonalizada = String.format("%s\n[Lembre que você está conversando com %s]",
                        personaSelected, usuario.getNome());
                conversa.setPersona(personaPersonalizada);

            }

            conversa.adicionarMensagem("user", mensagem);

            var promptBuilder = chatClient.prompt()
                    .system(conversa.getPersona())
                    .messages(conversa.getMensagensParaPrompt());

            String resposta = promptBuilder.call().content();

            conversa.adicionarMensagem("assistant", resposta);

            conversa.limitarHistorico(40);

            return ResponseEntity.ok(resposta);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Desculpe, ocorreu um erro ao processar sua mensagem. Por favor, tente novamente.");
        }
    }

    private ResponseEntity<String> escolhaPersona(Users user, String requestedPersona) {
        boolean modoTeste = false; // Altere para false quando terminar os testes

        List<UserPlugin> userPlugins = userPluginRepository.findByUserIdAndStatus(
                user.getId(), Status.ACTIVE
        );

        if (modoTeste) {
            Conversa conversa = historicoConversas.get(user.getId());
            if (conversa != null) {
                conversa.setPersona(getPersonaByType(requestedPersona));
            }
            return ResponseEntity.ok("[MODO TESTE] Pronto! Agora sou o Atom " + requestedPersona);
        }

        // Verifica se o plugin do usuário permite a persona solicitada
        boolean hasAccess = modoTeste; // Em modo teste, tem acesso a tudo

        if (!modoTeste && !userPlugins.isEmpty()) {

            List<String> nomesPlugins = new ArrayList<>();
            userPlugins.forEach(userPlugin -> nomesPlugins.add(userPlugin.getPlugin().getName().toLowerCase()));

            hasAccess = switch (requestedPersona.toLowerCase()) {

                case "baiano" -> {
                    for (String nomePlugin : nomesPlugins) {
                        if (nomePlugin.contains("ba")){
                            disableOthersPluginsAndEnableThis(user, "ba");
                            yield true;
                        }
                    }
                    yield false;
                }
                case "mineiro" -> {
                    for (String nomePlugin : nomesPlugins) {
                        if (nomePlugin.contains("mg")){
                            disableOthersPluginsAndEnableThis(user, "mg");
                            yield true;
                        }
                    }
                    yield false;
                }
                case "carioca" -> {
                    for (String nomePlugin : nomesPlugins) {
                        if (nomePlugin.contains("rj")){
                            disableOthersPluginsAndEnableThis(user, "rj");
                            yield true;
                        }
                    }
                    yield false;
                }
                case "gaucho" -> {
                    for (String nomePlugin : nomesPlugins) {
                        if (nomePlugin.contains("rs")){
                            disableOthersPluginsAndEnableThis(user, "rs");
                            yield true;
                        }
                    }
                    yield false;
                }
                case "atom", "padrão", "padrao" -> {
                    userPluginService.disablePersonaPlugins(user);
                    yield true;
                }// Sempre tem acesso ao Atom padrão

                default -> false;

            };

            if (hasAccess) {
                Conversa conversa = historicoConversas.get(user.getId());
                if (conversa != null) {
                    conversa.setPersona(getPersonaByType(requestedPersona));
                }
                return ResponseEntity.ok("Pronto! Agora sou o " + requestedPersona);
            }
        }

        return ResponseEntity.ok(
                "Você não tem acesso a essa persona. " +
                        "Ative o plugin correspondente para usar essa característica."
        );
    }


    private void disableOthersPluginsAndEnableThis(Users user, String plugin) {
        userPluginService.disablePersonaPlugins(user);

        UserPlugin userPlugin = switch (plugin){
            case "ba" -> userPluginRepository.findByUserIdAndPluginNameContains(user.getId(), "ba");
            case "mg" -> userPluginRepository.findByUserIdAndPluginNameContains(user.getId(), "mg");
            case "rj" -> userPluginRepository.findByUserIdAndPluginNameContains(user.getId(), "rj");
            case "rs" -> userPluginRepository.findByUserIdAndPluginNameContains(user.getId(), "rs");
            default -> null;
        };
        if (userPlugin == null)
            return;

        userPluginService.enableUserPLugin(userPlugin);
    }

    private String getPersonaByType(String type) {
        if (type == null) return persona;

        return switch (type.toLowerCase()) {
            case "baiano" -> personaBaiano;
            case "mineiro" -> personaMineiro;
            case "carioca" -> personaCarioca;
            case "gaucho" -> personaGaucho;
            case "atom", "padrão", "padrao" -> persona;
            default -> persona;
        };
    }

    private Optional<String> detectarPersonaSolicitada(String mensagem) {
        // Converte para minúsculas e remove espaços extras
        String msg = mensagem.trim().toLowerCase();

        // Padrões para cada persona
        if (msg.matches("^quero falar com (o )?baiano$")) {
            return Optional.of("baiano");
        }
        if (msg.matches("^quero falar com (o )?mineiro$")) {
            return Optional.of("mineiro");
        }
        if (msg.matches("^quero falar com (o )?carioca$")) {
            return Optional.of("carioca");
        }
        if (msg.matches("^quero falar com (o )?gaucho$")) {
            return Optional.of("gaucho");
        }
        if (msg.matches("^quero falar com (o )?(original|padr[aã]o|normal)$")) {
            return Optional.of("padrao");
        }

        return Optional.empty();
    }

    private String getPersona(Users user) {

        UserPlugin userPlugin =
                userPluginRepository.findByUserIdAndStatusAndEnabled(user.getId(), Status.ACTIVE, true);

        if (userPlugin == null)
            return persona;

        String pluginName = userPlugin.getPlugin().getName().toLowerCase();
        if (pluginName.contains("ba"))
            return personaBaiano;
        if (pluginName.contains("rj"))
            return personaCarioca;
        if (pluginName.contains("mg"))
            return personaMineiro;
        if (pluginName.contains("rs"))
            return personaGaucho;

        return persona;
    }

    @GetMapping("/historico")
    public ResponseEntity<List<Mensagem>> obterHistorico(Authentication authentication) {
        try {
            Users usuario = (Users) authentication.getPrincipal();
            Conversa conversa = historicoConversas.get(usuario.getId());
            return ResponseEntity.ok(
                    conversa != null ? conversa.getMensagens() : Collections.emptyList()
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Collections.emptyList());
        }
    }

    @DeleteMapping("/historico")
    public ResponseEntity<Void> limparHistorico(Authentication authentication) {
        try {
            Users usuario = (Users) authentication.getPrincipal();
            historicoConversas.remove(usuario.getId());
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    private String verificarFrasesDeCrise(String conteudo) {
        for (String chave : RESPOSTAS_CRISE_ALTA.keySet()) {
            if (conteudo.contains(chave)) {
                return RESPOSTAS_CRISE_ALTA.get(chave);
            }
        }

        for (String chave : RESPOSTAS_CRISE_MEDIA.keySet()) {
            if (conteudo.contains(chave)) {
                return RESPOSTAS_CRISE_MEDIA.get(chave);
            }
        }
        return null;
    }


    public static class MensagemDTO {
        private String conteudo;
        private String mensagem;

        public String getConteudo() {
            return conteudo;
        }

        public String getMensagem() {
            return mensagem;
        }

        public void setConteudo(String conteudo) {
            this.conteudo = conteudo;
        }

        public void setMensagem(String mensagem) {
            this.mensagem = mensagem;
        }
    }

    private static class Conversa {
        private final Long userId;
        private String persona;
        private final List<Mensagem> mensagens = new ArrayList<>();
        private LocalDateTime ultimaAtualizacao;

        public Conversa(Long userId) {
            this.userId = userId;
            this.ultimaAtualizacao = LocalDateTime.now();
        }

        public void adicionarMensagem(String role, String conteudo) {
            this.mensagens.add(new Mensagem(role, conteudo));
            this.ultimaAtualizacao = LocalDateTime.now();
        }

        public List<Mensagem> getMensagens() {
            return Collections.unmodifiableList(mensagens);
        }

        public List<Message> getMensagensParaPrompt() {
            return mensagens.stream()
                    .map(msg -> "user".equals(msg.getRole())
                            ? new UserMessage(msg.getConteudo())
                            : new AssistantMessage(msg.getConteudo()))
                    .collect(Collectors.toList());
        }

        public void limitarHistorico(int tamanhoMaximo) {
            while (mensagens.size() > tamanhoMaximo) {
                mensagens.remove(0);
            }
        }

        public String getPersona() {
            return persona != null ? persona : "Você é o Atom, um assistente virtual atencioso e prestativo.";
        }

        public void setPersona(String persona) {
            this.persona = persona;
        }
    }

    public static class Mensagem {
        private final String role;
        private final String conteudo;
        private final LocalDateTime timestamp;

        public Mensagem(String role, String conteudo) {
            this.role = role;
            this.conteudo = conteudo;
            this.timestamp = LocalDateTime.now();
        }

        public String getRole() {
            return role;
        }

        public String getConteudo() {
            return conteudo;
        }

        public LocalDateTime getTimestamp() {
            return timestamp;
        }
    }
}