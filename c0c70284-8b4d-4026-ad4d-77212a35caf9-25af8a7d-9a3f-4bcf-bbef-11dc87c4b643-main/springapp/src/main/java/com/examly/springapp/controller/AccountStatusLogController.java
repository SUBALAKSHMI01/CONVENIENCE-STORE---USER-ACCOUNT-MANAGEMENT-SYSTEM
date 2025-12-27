package com.examly.springapp.controller;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.service.AccountStatusLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accountstatuslogs")
public class AccountStatusLogController {

    @Autowired
    private AccountStatusLogService accountStatusLogService;

    @PostMapping
    public ResponseEntity<AccountStatusLog> createAccountStatusLog(@RequestBody AccountStatusLog accountStatusLog) {
        AccountStatusLog createdAccountStatusLog = accountStatusLogService.createAccountStatusLog(accountStatusLog);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAccountStatusLog);
    }

    @GetMapping
    public ResponseEntity<List<AccountStatusLog>> getAllAccountStatusLogs() {
        List<AccountStatusLog> accountStatusLogs = accountStatusLogService.getAllAccountStatusLogs();
        return ResponseEntity.ok(accountStatusLogs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountStatusLog> getAccountStatusLogById(@PathVariable Long id) {
        AccountStatusLog accountStatusLog = accountStatusLogService.getAccountStatusLogById(id);
        if (accountStatusLog != null) {
            return ResponseEntity.ok(accountStatusLog);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountStatusLog> updateAccountStatusLog(@PathVariable Long id, @RequestBody AccountStatusLog accountStatusLog) {
        AccountStatusLog updatedAccountStatusLog = accountStatusLogService.updateAccountStatusLog(id, accountStatusLog);
        if (updatedAccountStatusLog != null) {
            return ResponseEntity.ok(updatedAccountStatusLog);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccountStatusLog(@PathVariable Long id) {
        accountStatusLogService.deleteAccountStatusLog(id);
        return ResponseEntity.noContent().build();
    }
}