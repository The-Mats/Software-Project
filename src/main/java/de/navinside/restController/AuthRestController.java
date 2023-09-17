package de.navinside.restController;


import de.navinside.model.Account;
import de.navinside.model.Task;
import de.navinside.repository.AccountRepository;
import de.navinside.restController.pojo.LoggedInUser;
import de.navinside.security.AuthService;
import de.navinside.security.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AuthRestController {
    @Autowired
    AccountRepository accountRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @PostMapping("/api-login")
    public ResponseEntity<LoggedInUser> checkLogin(@RequestParam String username,@RequestParam String password) {
        System.out.println("Test");
        Account account = accountRepository.findByUsername(username);
        if (passwordEncoder.matches(password, account.getPassword())) {
            System.out.println("Ja");
            return new ResponseEntity<>(new LoggedInUser(account.getId(), account.getName(), AuthService.generateToken(username, account.getId())), new HttpHeaders(), HttpStatus.OK);
        }

        return new ResponseEntity<>(null, new HttpHeaders(), HttpStatus.UNAUTHORIZED);
    }
}
