package de.navinside.repository;

import de.navinside.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Long> {
    List<Account> findByUsernameContains(String name);

    Account findByUsernameIgnoreCase(String username);
    List<Account> findByNameContains(String name);

    Account findByUsername(String username);
    Boolean existsByUsername(String username);

}
