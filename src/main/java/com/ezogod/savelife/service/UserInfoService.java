package com.ezogod.savelife.service;

import com.ezogod.savelife.dto.UserInfoDto;
import com.ezogod.savelife.repository.UserInfoRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserInfoService {

    Logger logger = LoggerFactory.getLogger(UserInfoService.class);

    private final UserInfoRepository userInfoRepository;

    public Mono<UserInfoDto> findById(String id) {
        return userInfoRepository.findById(id)
                .map(UserInfoDto::fromEntity);
    }

    public Mono<UserInfoDto> findByEmail(String email) {
        return userInfoRepository.findByEmail(email)
                .map(UserInfoDto::fromEntity);
    }

    public Flux<UserInfoDto> findAll() {
        return userInfoRepository.findAll()
                .map(UserInfoDto::fromEntity);
    }

    public Mono<UserInfoDto> save(UserInfoDto request) {
        return userInfoRepository.save(request.toEntity())
                .map(UserInfoDto::fromEntity)
                .doOnSuccess(s -> logger.info("SE GUARDO EL USUARIO: {}", s.getName()));
    }

    public Mono<Void> deleteById(String id) {
        return userInfoRepository.deleteById(id)
                .doOnSuccess(s -> logger.info("SE ElIMINO EL USUARIO CON ID: {}", id));
    }
}
