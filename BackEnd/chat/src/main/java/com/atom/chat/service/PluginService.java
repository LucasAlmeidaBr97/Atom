package com.atom.chat.service;

import com.atom.chat.model.Plugin;
import com.atom.chat.model.enums.Status;
import com.atom.chat.repository.PluginRepository;
import com.atom.chat.service.responseBuilder.ResponseBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class PluginService {

    @Autowired
    private ResponseBuilder responseBuilder;
    @Autowired
    private PluginRepository pluginRepository;

    public ResponseEntity<?> addPlugin(Plugin plugin){
        plugin.setStatus(Status.ACTIVE);

        pluginRepository.save(plugin);

        return responseBuilder.build(HttpStatus.CREATED);
    }

    public ResponseEntity<?> getAllplugins() {
        return responseBuilder.build(pluginRepository.findAll(), HttpStatus.OK);
    }
}
