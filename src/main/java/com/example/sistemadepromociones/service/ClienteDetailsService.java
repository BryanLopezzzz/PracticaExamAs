package com.example.sistemadepromociones.service;


import com.example.sistemadepromociones.model.Cliente;
import com.example.sistemadepromociones.repository.ClienteRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ClienteDetailsService implements UserDetailsService {

    private final ClienteRepository clienteRepository;

    public ClienteDetailsService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        Cliente cliente = clienteRepository.findByLogin(username)
                .orElseThrow(() -> new UsernameNotFoundException("No encontrado"));

        return User.builder()
                .username(cliente.getLogin())
                .password(cliente.getPassword())  // ya viene encriptado
                .roles("USER")
                .build();
    }
}
