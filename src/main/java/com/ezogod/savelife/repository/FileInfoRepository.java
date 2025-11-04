package com.ezogod.savelife.repository;

import com.ezogod.savelife.entity.FileInfo;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;

public interface FileInfoRepository extends ReactiveMongoRepository<FileInfo, String> {

    Flux<FileInfo> findAllByIdParentFolderAndIdUser(String idParentFolder, String idUser);
}
