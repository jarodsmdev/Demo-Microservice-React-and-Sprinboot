package com.dreamteam.API.Rest.Backend.service;

import com.dreamteam.API.Rest.Backend.model.UserModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class UserModelService {

    private final List<UserModel> users = new ArrayList<>();

    public UserModelService() {
        // Datos simulados
        users.add(new UserModel(UUID.randomUUID(), "Juan", "Pérez", "https://avatar1.com", "Calle Falsa 123", true));
        users.add(new UserModel(UUID.randomUUID(), "María", "López", "https://avatar2.com", "Av. Siempre Viva 742", false));
        users.add(new UserModel(UUID.randomUUID(), "Carlos", "Gómez", "https://avatar3.com", "Calle Luna 55", true));
    }

    public List<UserModel> getAllUsers() {
        return users;
    }
}
