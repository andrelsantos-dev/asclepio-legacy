package br.com.asclepio.employees;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AdministratorDao extends JpaRepository<Administrator, Long> {

}
