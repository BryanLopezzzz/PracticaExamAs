package com.example.sistemadepromociones.service;

import com.example.sistemadepromociones.model.Cliente;
import com.example.sistemadepromociones.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public Cliente buscarPorLogin(String login) {
        return clienteRepository.findByLogin(login).orElse(null);
    }
}
