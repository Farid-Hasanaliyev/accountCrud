package com.account.demo.repository;

import com.account.demo.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    List<Account> findByDeletedFalse();

    Optional<Account> findByIdAndDeletedFalse(Long id);
}