package com.ezogod.savelife.repository;

import com.ezogod.savelife.entity.FolderInfo;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface FolderInfoRepository extends ReactiveMongoRepository<FolderInfo, String> {

}
