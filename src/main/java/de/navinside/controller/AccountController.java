package de.navinside.controller;

import de.navinside.model.Account;
import de.navinside.repository.AccountRepository;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AccountController {

    @Autowired
    AccountRepository accountRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @RequestMapping(value = "/accounts-management", method = RequestMethod.GET)
    public String showAccounts(final Account account, Model model) {
        model.addAttribute("actualAccount", new Account("Name", "Benutzername", "Passwort", "Rolle"));
        model.addAttribute("accounts", accountRepository.findAll());
        return "accounts-management";
    }

    @RequestMapping(value = "/accounts-management", method = RequestMethod.POST)
    public String createAccount(@Valid Account account, final BindingResult bindingResult, Model model) {
        Account newAccount = new Account("Name", "Benutzername", "Passwort", "Rolle");
        if (bindingResult.hasErrors()) {
            model.addAttribute("actualAccount", newAccount);
            model.addAttribute("accounts", accountRepository.findAll());
            return "accounts-management";
        }

        if (accountRepository.findByUsernameIgnoreCase(account.getUsername()) != null) {
            model.addAttribute("actualAccount", account);
            model.addAttribute("accounts", accountRepository.findAll());
            return "accounts-management";
        }

        String pw = passwordEncoder.encode(account.getPassword());
        account.setPassword(pw);
        accountRepository.save(account);
        model.addAttribute("actualAccount", new Account("Name", "Benutzername", "Passwort", "Rolle"));
        model.addAttribute("accounts", accountRepository.findAll());
        return "redirect:/accounts-management";
    }

    @RequestMapping(value = "/accounts-management/delete", method = RequestMethod.GET)
    public String deleteAccount(@RequestParam(name="accountId") String accountId, Model model) {
        Account account = accountRepository.findById(Long.parseLong(accountId)).get();
        accountRepository.delete(account);
        return "redirect:/accounts-management";
    }

    @RequestMapping(value = "/edit_account/{accountId}", method = RequestMethod.GET)
    public String getAccounts( @PathVariable("accountId") String accountId, final Account account, Model model) {
        Account actualAccount = accountRepository.findById(Long.parseLong(accountId)).get();
        model.addAttribute("actualAccount", actualAccount);
        model.addAttribute("accounts", accountRepository.findAll());
        return "edit_account";
    }

    @RequestMapping(value = "/edit_account/{accountId}", method = RequestMethod.POST)
    public String createAccount(@PathVariable("accountId") String accountId, @Valid Account account, final BindingResult bindingResult, Model model) {
        Account actualAccount = accountRepository.findById(Long.parseLong(accountId)).get();
        if (bindingResult.hasErrors()) {
        model.addAttribute("actualAccount", actualAccount);
            model.addAttribute("accounts", accountRepository.findAll());
            return "accounts-management";
        }

        if (accountRepository.findByUsernameIgnoreCase(account.getUsername()) != null) {
            model.addAttribute("actualAccount", actualAccount);
            model.addAttribute("accounts", accountRepository.findAll());
            return "accounts-management";
        }

        String pw = passwordEncoder.encode(account.getPassword());
        account.setPassword(pw);
        accountRepository.save(account);
        model.addAttribute("actualAccount", new Account("Name", "Benutzername", "Passwort", "Rolle"));
        model.addAttribute("accounts", accountRepository.findAll());
        return "redirect:/accounts-management";
    }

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
