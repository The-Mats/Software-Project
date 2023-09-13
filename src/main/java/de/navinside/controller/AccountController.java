package de.navinside.controller;

import de.navinside.model.Account;
import de.navinside.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class AccountController {

    @Autowired
    AccountRepository accountRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/accounts/new")
    public String showCreateAccount(Model model, Account account) {
        return "create-account";
    }


    @PostMapping("/accounts/new")
    public String saveAccount(Account account, BindingResult bindingResult, Model model) {
        if (accountRepository.findByUsernameIgnoreCase(account.getUsername()) != null) {
            System.out.println("Username is taken." + account.getRole());
            model.addAttribute("account", account);
            model.addAttribute("username_taken", true);
            return "create-account";
        }
        String pw = passwordEncoder.encode(account.getPassword());
        System.out.println(pw);
        account.setPassword(pw);

        accountRepository.save(account);

        return "redirect:/accounts/new";
    }


}
