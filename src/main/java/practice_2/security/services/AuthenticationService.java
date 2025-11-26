package practice_2.security.services;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import practice_2.security.AccountRepository;

@Service
public class AuthenticationService implements UserDetailsService {
    private final AccountRepository accountRepo;

    public AuthenticationService(AccountRepository accountRepo) {
        this.accountRepo = accountRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        return accountRepo.findByLogin(login);
    }
}
