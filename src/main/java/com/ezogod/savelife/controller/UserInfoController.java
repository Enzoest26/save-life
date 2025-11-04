package com.ezogod.savelife.controller;

import com.ezogod.savelife.dto.UserInfoDto;
import com.ezogod.savelife.service.UserInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserInfoController {

    private final UserInfoService userInfoService;

    @GetMapping("/{id}")
    public Mono<UserInfoDto> findById(@PathVariable String id) {
        return userInfoService.findById(id);
    }

    @GetMapping("/email/{email}")
    public Mono<UserInfoDto> findByEmail(@PathVariable String email) {
        return userInfoService.findByEmail(email);
    }

    @GetMapping("/findAll")
    public Flux<UserInfoDto> findAll() {
        return userInfoService.findAll();
    }

    @PostMapping
    public Mono<UserInfoDto> save(@RequestBody UserInfoDto request) {
        return userInfoService.save(request);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> deleteById(@PathVariable String id) {
        return userInfoService.deleteById(id);
    }

}
