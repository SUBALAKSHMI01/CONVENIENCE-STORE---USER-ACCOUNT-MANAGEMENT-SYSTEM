package com.examly.springapp.controller;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.service.UserRoleMappingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {

    @Autowired
    private UserRoleMappingService userRoleMappingService;

    @PostMapping
    public ResponseEntity<UserRoleMapping> createUserRoleMapping(@RequestBody UserRoleMapping userRoleMapping) {
        UserRoleMapping createdUserRoleMapping = userRoleMappingService.createUserRoleMapping(userRoleMapping);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUserRoleMapping);
    }

    @GetMapping
    public ResponseEntity<List<UserRoleMapping>> getAllUserRoleMappings() {
        List<UserRoleMapping> userRoleMappings = userRoleMappingService.getAllUserRoleMappings();
        return ResponseEntity.ok(userRoleMappings);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserRoleMapping> getUserRoleMappingById(@PathVariable Long id) {
        UserRoleMapping userRoleMapping = userRoleMappingService.getUserRoleMappingById(id);
        if (userRoleMapping != null) {
            return ResponseEntity.ok(userRoleMapping);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserRoleMapping> updateUserRoleMapping(@PathVariable Long id, @RequestBody UserRoleMapping userRoleMapping) {
        UserRoleMapping updatedUserRoleMapping = userRoleMappingService.updateUserRoleMapping(id, userRoleMapping);
        if (updatedUserRoleMapping != null) {
            return ResponseEntity.ok(updatedUserRoleMapping);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserRoleMapping(@PathVariable Long id) {
        userRoleMappingService.deleteUserRoleMapping(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRoleMapping>> getUserRoleMappingsByUserId(@PathVariable Long userId) {
        List<UserRoleMapping> userRoleMappings = userRoleMappingService.getUserRoleMappingsByUserId(userId);
        if (userRoleMappings.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(userRoleMappings);
    }

    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<UserRoleMapping> getUserRoleMappingByUserIdAndRoleId(@PathVariable Long userId, @PathVariable Long roleId) {
        UserRoleMapping userRoleMapping = userRoleMappingService.getUserRoleMappingByUserIdAndRoleId(userId, roleId);
        if (userRoleMapping != null) {
            return ResponseEntity.ok(userRoleMapping);
        }
        return ResponseEntity.notFound().build();
    }
}