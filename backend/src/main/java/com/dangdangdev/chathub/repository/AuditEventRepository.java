package com.dangdangdev.chathub.repository;

import com.dangdangdev.chathub.domaine.AuditEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AuditEventRepository extends
                                      JpaRepository<AuditEvent, UUID>
{
}
