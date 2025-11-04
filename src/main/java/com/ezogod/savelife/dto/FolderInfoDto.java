package com.ezogod.savelife.dto;

import com.ezogod.savelife.entity.FolderInfo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FolderInfoDto {

    private String id;

    private String path; //Full path

    private String idParentFolder; //Can be null = father

    private String idUser;

    private FolderInfoDto parentFolder;

    public static FolderInfoDto fromEntity(FolderInfo dto) {
        return FolderInfoDto.builder()
                .id(dto.getId())
                .path(dto.getPath())
                .idParentFolder(dto.getIdParentFolder())
                .idUser(dto.getIdUser())
                .build();
    }

    public FolderInfo toEntity() {
        return FolderInfo.builder()
                .id(id)
                .path(path)
                .idParentFolder(idParentFolder)
                .idUser(idUser)
                .build();
    }
}
