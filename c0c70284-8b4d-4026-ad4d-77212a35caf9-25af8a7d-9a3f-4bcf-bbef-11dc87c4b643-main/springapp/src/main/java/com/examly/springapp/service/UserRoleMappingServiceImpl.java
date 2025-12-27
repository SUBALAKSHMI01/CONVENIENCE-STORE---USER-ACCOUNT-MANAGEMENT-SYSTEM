package com.examly.springapp.service;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserRoleMappingServiceImpl implements UserRoleMappingService {
    
    @Autowired
    private UserRoleMappingRepo userRoleMappingRepo;

    @Override
    public UserRoleMapping createUserRoleMapping(UserRoleMapping userRoleMapping) {
        return userRoleMappingRepo.save(userRoleMapping);
    }

    @Override
    public List<UserRoleMapping> getAllUserRoleMappings() {
        return userRoleMappingRepo.findAll();
    }

    @Override
    public UserRoleMapping getUserRoleMappingById(Long id) {
        return userRoleMappingRepo.findById(id).orElse(null);
    }

    @Override
    public UserRoleMapping updateUserRoleMapping(Long id, UserRoleMapping userRoleMapping) {
        if (userRoleMappingRepo.existsById(id)) {
            userRoleMapping.setId(id);
            return userRoleMappingRepo.save(userRoleMapping);
        }
        return null;
    }

    @Override
    public void deleteUserRoleMapping(Long id) {
        userRoleMappingRepo.deleteById(id);
    }

    @Override
    public List<UserRoleMapping> getUserRoleMappingsByUserId(Long userId) {
        return userRoleMappingRepo.findByUserId(userId);
    }

    @Override
    public UserRoleMapping getUserRoleMappingByUserIdAndRoleId(Long userId, Long roleId) {
        return userRoleMappingRepo.findByUserIdAndRoleId(userId, roleId).orElse(null);
    }
}