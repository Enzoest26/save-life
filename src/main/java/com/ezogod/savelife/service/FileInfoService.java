package com.ezogod.savelife.service;

import com.ezogod.savelife.dto.FileInfoDto;
import com.ezogod.savelife.repository.FileInfoRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class FileInfoService {

    private final FileInfoRepository fileInfoRepository;

    private final UserInfoService userInfoService;

    private final FolderInfoService folderInfoService;

    Logger logger = LoggerFactory.getLogger(FileInfoService.class);

    public Mono<FileInfoDto> findById(String id) {
        return fileInfoRepository.findById(id)
                .map(FileInfoDto::fromEntity)
                .flatMap(response -> Mono.zip(
                                folderInfoService.findById(response.getIdParentFolder()),
                                userInfoService.findById(response.getIdUser())
                        ).map(tuple -> {
                            response.setParentFolder(tuple.getT1());
                            response.setUserInfo(tuple.getT2());
                            return response;
                        })
                );
    }

    public Flux<FileInfoDto> findAllByIdParentFolderAndIdUser(String idParentFolder, String idUser) {
        return fileInfoRepository.findAllByIdParentFolderAndIdUser(idParentFolder, idUser)
                .map(FileInfoDto::fromEntity);
    }

    public Mono<FileInfoDto> save(FileInfoDto request) {
        return fileInfoRepository.save(request.toEntity())
                .map(FileInfoDto::fromEntity)
                .doOnSuccess(dto -> logger.info("SE GUARDO EL ARCHIVO: {}", dto.getName()));
    }

    public Mono<Void> deleteById(String id) {
        return fileInfoRepository.deleteById(id);
    }
}
