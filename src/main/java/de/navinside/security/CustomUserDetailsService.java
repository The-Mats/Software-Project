package de.navinside.security;

import de.navinside.model.Account;
import de.navinside.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    AccountRepository accountRepository;

    @Bean
    protected static PasswordEncoder getPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Override
    public UserDetails loadUserByUsername(final String username) throws UsernameNotFoundException {

        Account account = accountRepository.findByUsernameIgnoreCase(username);

        if (account == null ) { //|| account.getRole().equals("service")
            throw new UsernameNotFoundException(String.format("User '%s' not found.", username));
        }

        return User.withUsername(account.getUsername()).password(account.getPassword()).roles(account.getRole()).authorities(account.getRole()).build();
    }

}
