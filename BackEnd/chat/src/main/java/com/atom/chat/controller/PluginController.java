package com.atom.chat.controller;

import com.atom.chat.service.responseBuilder.ResponseBuilder;
import com.atom.chat.model.Plugin;
import com.atom.chat.service.PluginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/plugin")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@PreAuthorize("hasRole('ADMIN')")
public class PluginController {

    @Autowired
    private ResponseBuilder responseBuilder;
    @Autowired
    private PluginService pluginService;

    @PostMapping("/add")
    public ResponseEntity<?> addPlugin(@RequestBody Plugin plugin){

        if (plugin.getName().isEmpty()) return responseBuilder.build("Nome não pode ser nulo.", HttpStatus.BAD_REQUEST);

        return pluginService.addPlugin(plugin);

    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAllPlugins(){
        return pluginService.getAllplugins();
    }

}
