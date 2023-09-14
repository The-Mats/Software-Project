package de.navinside.restController;


import de.navinside.model.Task;
import de.navinside.restController.pojo.LoggedInUser;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AuthRestController {
    @PostMapping("/api/login")
    public ResponseEntity<LoggedInUser> checkLogin(@RequestParam String username, @RequestParam String password) {
        System.out.println("Angefragt");
        return new ResponseEntity<>(new LoggedInUser(3, "Cooler Mann", "1w43"), new HttpHeaders(), HttpStatus.OK);
    }
}
//401 zurücksenden
