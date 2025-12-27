package com.examly.springapp.service;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.repository.AccountStatusLogRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AccountStatusLogServiceImpl implements AccountStatusLogService {
    
    @Autowired
    private AccountStatusLogRepo accountStatusLogRepo;

    @Override
    public AccountStatusLog createAccountStatusLog(AccountStatusLog accountStatusLog) {
        return accountStatusLogRepo.save(accountStatusLog);
    }

    @Override
    public List<AccountStatusLog> getAllAccountStatusLogs() {
        return accountStatusLogRepo.findAll();
    }

    @Override
    public AccountStatusLog getAccountStatusLogById(Long id) {
        return accountStatusLogRepo.findById(id).orElse(null);
    }

    @Override
    public AccountStatusLog updateAccountStatusLog(Long id, AccountStatusLog accountStatusLog) {
        if (accountStatusLogRepo.existsById(id)) {
            accountStatusLog.setId(id);
            return accountStatusLogRepo.save(accountStatusLog);
        }
        return null;
    }

    @Override
    public void deleteAccountStatusLog(Long id) {
        accountStatusLogRepo.deleteById(id);
    }
}