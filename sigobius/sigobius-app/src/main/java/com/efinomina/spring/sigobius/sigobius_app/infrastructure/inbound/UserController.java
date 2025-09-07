package com.efinomina.spring.sigobius.sigobius_app.infrastructure.inbound;

import com.efinomina.spring.sigobius.sigobius_app.aplication.service.UserService;
import com.efinomina.spring.sigobius.sigobius_app.domain.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * Obtener todos los usuarios
     */
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    /**
     * Obtener un usuario por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        Optional<User> user = userService.getUserById(id);
        return user.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Crear un nuevo usuario
     */
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User savedUser = userService.saveUser(user);
        return ResponseEntity.ok(savedUser);
    }

    /**
     * Actualizar un usuario existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        try {
            user.setIdUser(id.intValue());
            User updatedUser = userService.updateUser(user);
            return ResponseEntity.ok(updatedUser);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Eliminar un usuario
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Buscar usuarios por nombre
     */
    @GetMapping("/search")
    public ResponseEntity<List<User>> searchUsersByName(@RequestParam String name) {
        List<User> users = userService.findUsersByName(name);
        return ResponseEntity.ok(users);
    }

    /**
     * Contar total de usuarios
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countUsers() {
        long count = userService.countUsers();
        return ResponseEntity.ok(count);
    }

    /**
     * Información de la tabla users
     */
    @GetMapping("/info")
    public ResponseEntity<String> getUserTableInfo() {
        long totalUsers = userService.countUsers();
        List<User> allUsers = userService.getAllUsers();
        
        StringBuilder info = new StringBuilder();
        info.append("📊 Información de la tabla 'user':\n\n");
        info.append("Total de usuarios: ").append(totalUsers).append("\n\n");
        
        if (!allUsers.isEmpty()) {
            info.append("Primeros 5 usuarios:\n");
            allUsers.stream().limit(5).forEach(user -> {
                info.append("- ID: ").append(user.getIdUser())
                    .append(", Nombre: ").append(user.getNameUser())
                    .append(", Email: ").append(user.getEmlUser())
                    .append("\n");
            });
        }
        
        return ResponseEntity.ok(info.toString());
    }
}

