package br.com.asclepio.auth;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleDao extends JpaRepository<Role, Long>{
	Optional<Role> findByName(RoleName roleName);
}
