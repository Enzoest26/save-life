package com.ezogod.savelife.service;

import com.ezogod.savelife.dto.FolderInfoDto;
import com.ezogod.savelife.repository.FolderInfoRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class FolderInfoService {

    private final FolderInfoRepository folderInfoRepository;

    Logger logger = LoggerFactory.getLogger(FolderInfoService.class);

    public Mono<FolderInfoDto> findById(String id) {
        return folderInfoRepository.findById(id)
                .map(FolderInfoDto::fromEntity)
                .doOnError(e -> logger.error("OCURRIÓ UN ERROR: {}", e.getMessage()));
    }

    public Flux<FolderInfoDto> findAll() {
        return folderInfoRepository.findAll()
                .map(FolderInfoDto::fromEntity);
    }

    public Mono<FolderInfoDto> save(FolderInfoDto request) {
        return folderInfoRepository.save(request.toEntity())
                .map(FolderInfoDto::fromEntity)
                .doOnSuccess(dto -> logger.info("SE GUARDÓ LA CARPETA: {}", dto.getPath()));
    }

    public Mono<Void> deleteById(String id) {
        return folderInfoRepository.deleteById(id)
                .doOnSuccess(unused -> logger.info("SE ELIMINÓ LA CARPETA CON ID: {}", id));
    }
}
