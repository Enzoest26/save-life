package com.ezogod.savelife.controller;

import com.ezogod.savelife.dto.FolderInfoDto;
import com.ezogod.savelife.service.FolderInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/folders")
public class FolderInfoController {

    private final FolderInfoService folderInfoService;

    @GetMapping("/{id}")
    public Mono<ResponseEntity<FolderInfoDto>> findById(@PathVariable String id) {
        return folderInfoService.findById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @GetMapping
    public Flux<FolderInfoDto> findAll() {
        return folderInfoService.findAll();
    }

    @PostMapping
    public Mono<FolderInfoDto> save(@RequestBody FolderInfoDto folderInfoDto) {
        return folderInfoService.save(folderInfoDto);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> deleteById(@PathVariable String id) {
        return folderInfoService.deleteById(id);
    }
}
