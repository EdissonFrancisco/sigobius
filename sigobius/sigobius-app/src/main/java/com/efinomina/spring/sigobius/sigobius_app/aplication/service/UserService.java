package com.efinomina.spring.sigobius.sigobius_app.aplication.service;

import com.efinomina.spring.sigobius.sigobius_app.domain.model.User;
import com.efinomina.spring.sigobius.sigobius_app.domain.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    /**
     * Obtener todos los usuarios
     */
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    /**
     * Obtener un usuario por ID
     */
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    /**
     * Guardar un nuevo usuario
     */
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    /**
     * Actualizar un usuario existente
     */
    public User updateUser(User user) {
        if (user.getIdUser() != null && userRepository.findById((long) user.getIdUser()).isPresent()) {
            return userRepository.save(user);
        }
        throw new RuntimeException("Usuario no encontrado");
    }

    /**
     * Eliminar un usuario por ID
     */
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    /**
     * Buscar usuarios por nombre
     */
    public List<User> findUsersByName(String name) {
        // Ejemplo de método personalizado que puedes agregar al repositorio
        return userRepository.findAll().stream()
                .filter(user -> user.getNameUser() != null && 
                               user.getNameUser().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    /**
     * Contar total de usuarios
     */
    public long countUsers() {
        return userRepository.count();
    }
}

