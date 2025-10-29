package com.dreamteam.API.Rest.Backend.repository;

import com.dreamteam.API.Rest.Backend.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface IUserModelRepository extends JpaRepository<UserModel, UUID> {

}
