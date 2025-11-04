package com.ezogod.savelife.controller;

import com.ezogod.savelife.dto.FileInfoDto;
import com.ezogod.savelife.service.FileInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/files")
public class FileInfoController {

    private final FileInfoService fileInfoService;

    @GetMapping("/{id}")
    public Mono<FileInfoDto> findById(@PathVariable String id) {
        return fileInfoService.findById(id);
    }

    @GetMapping("/parentFolder/{idParentFolder}/user/{idUser}")
    public Flux<FileInfoDto> findAllByIdParentFolderAndIdUser(@PathVariable String idParentFolder, @PathVariable String idUser) {
        return fileInfoService.findAllByIdParentFolderAndIdUser(idParentFolder, idUser);
    }

    @PostMapping
    public Mono<FileInfoDto> save(@RequestBody FileInfoDto fileInfoDto) {
        return fileInfoService.save(fileInfoDto);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> deleteById(@PathVariable String id) {
        return fileInfoService.deleteById(id);
    }
}
