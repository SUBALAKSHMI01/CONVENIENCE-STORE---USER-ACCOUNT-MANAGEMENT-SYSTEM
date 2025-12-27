package com.examly.springapp.service;

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.repository.UserAccountRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserAccountServiceImpl implements UserAccountService {
    
    @Autowired
    private UserAccountRepo userAccountRepo;

    @Override
    public UserAccount createUserAccount(UserAccount userAccount) {
        return userAccountRepo.save(userAccount);
    }

    @Override
    public List<UserAccount> getAllUserAccounts() {
        return userAccountRepo.findAll();
    }

    @Override
    public UserAccount getUserAccountById(Long id) {
        return userAccountRepo.findById(id).orElse(null);
    }

    @Override
    public UserAccount updateUserAccount(Long id, UserAccount userAccount) {
        if (userAccountRepo.existsById(id)) {
            userAccount.setId(id);
            return userAccountRepo.save(userAccount);
        }
        return null;
    }

    @Override
    public void deleteUserAccount(Long id) {
        userAccountRepo.deleteById(id);
    }
}