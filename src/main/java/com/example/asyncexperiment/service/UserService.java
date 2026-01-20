package com.example.asyncexperiment.service;

import com.example.asyncexperiment.repository.UserRepository;
import com.example.asyncexperiment.repository.entity.UserDetailsEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository repository;


    //@Async("myTaskFoolExecutor")
    @Async
    public CompletableFuture<String> getUser() {
        var name = String.format("My User name : %s", Thread.currentThread().getName());
        log.info(name);
        //repository.persistUser();
        //System.out.println(1/0);
        return CompletableFuture.completedFuture(name);
    }

    public UserDetails save(UserDetailsEntity userDetails) {
        return repository.save(userDetails);
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return repository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }
}
