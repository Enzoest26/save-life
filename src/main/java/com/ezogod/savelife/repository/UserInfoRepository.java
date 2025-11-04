package com.ezogod.savelife.repository;

import com.ezogod.savelife.entity.UserInfo;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Mono;

public interface UserInfoRepository extends ReactiveMongoRepository<UserInfo, String> {

    Mono<UserInfo> findByEmail(String email);
}
