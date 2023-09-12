package de.navinside.security;

import de.navinside.model.Account;
import de.navinside.model.Manager;
import de.navinside.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    AccountRepository accountRepository;

    @Override
    public UserDetails loadUserByUsername(final String username) throws UsernameNotFoundException {

        Account account = accountRepository.findByUsernameIgnoreCase(username);

        if (account == null) {
            throw new UsernameNotFoundException(String.format("User '%s' not found.", username));
        }

        if (account instanceof Manager) {
            //System.out.printf("'%s' Manager logged in.%n", account.getUsername());
            return User.withUsername(account.getUsername()).password(account.getPassword()).roles("MANAGER").build();
        }

        return User.withUsername(account.getUsername()).password(account.getPassword()).roles("USER").build();
    }

}
