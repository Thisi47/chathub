package com.dangdangdev.chathub.domaine;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.Locale;
import java.util.UUID;

@Entity
@Table(name = "users")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserAccount {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private UUID id;

	@Column(name = "display_name", nullable = false,
			length = 80)
	private String displayName;

	@Column(nullable = false, unique = true, length = 254)
	private String email;

	@Column(name = "password_hashed", nullable = false,
			length =	100)
	private String passwordHashed;

	@Column(nullable = false)
	private Boolean enabled;

	@Column(name = "created_at", nullable = false,
			updatable =
			false)
	private Instant createdAt;

	@Column(name = "updated_at")
	@UpdateTimestamp
	private Instant updatedAt;

	public UserAccount(String displayName, String email,
	                   String passwordHashed)
	{
		this.displayName = displayName;
		this.email = email.strip().toLowerCase(Locale.ROOT);
		this.passwordHashed = passwordHashed;
		this.enabled = true;
	}

	@PrePersist
	public void prePersist() {
		var now = Instant.now();
		this.createdAt = now;
		this.updatedAt = now;
	}
}
