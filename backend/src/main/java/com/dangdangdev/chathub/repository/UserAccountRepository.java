package com.dangdangdev.chathub.repository;

import com.dangdangdev.chathub.domaine.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserAccountRepository extends
                                       JpaRepository<UserAccount, UUID>
{
}
