package de.navinside.restController;


import de.navinside.model.Account;
import de.navinside.model.Task;
import de.navinside.repository.AccountRepository;
import de.navinside.restController.pojo.LoggedInUser;
import de.navinside.security.AuthService;
import de.navinside.security.CustomUserDetailsService;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AuthRestController {
    @Autowired
    AccountRepository accountRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private static final Logger logger = LoggerFactory.getLogger(AuthRestController.class);


    @PostMapping("/api-login")
    public ResponseEntity<LoggedInUser> checkLogin(@RequestHeader String username, @RequestHeader String password) {
        Account account = accountRepository.findByUsernameIgnoreCase(username);
        if (passwordEncoder.matches(password, account.getPassword())) {
            logger.info("Passed new Token");
            return new ResponseEntity<>(new LoggedInUser(account.getId(), account.getName(), AuthService.generateToken(username, account.getId())), new HttpHeaders(), HttpStatus.OK);
        }

        logger.warn("Error logging in the user");
        return new ResponseEntity<>(null, new HttpHeaders(), HttpStatus.UNAUTHORIZED);
    }

    @PostMapping("/api/logout")
    public ResponseEntity<Void> logOut(HttpServletRequest request) {
        // Do Nothing for now
        return ResponseEntity.status(HttpStatus.OK).build();

    }

}
