package com.ezogod.savelife.dto;

import com.ezogod.savelife.entity.FileInfo;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@Builder
public class FileInfoDto {

    private String id;

    private String name;

    private Long size; //In bytes

    private String path;

    private String extension;

    private String type;

    private String idParentFolder;

    private FolderInfoDto parentFolder;

    private String url;

    private String serviceVersion;

    private String idUser;

    private UserInfoDto userInfo;

    public static FileInfoDto fromEntity(FileInfo fileInfo) {
        return FileInfoDto.builder()
                .extension(fileInfo.getExtension())
                .id(fileInfo.getId())
                .idParentFolder(fileInfo.getIdParentFolder())
                .name(fileInfo.getName())
                .path(fileInfo.getPath())
                .url(fileInfo.getUrl())
                .serviceVersion(fileInfo.getServiceVersion())
                .type(fileInfo.getType())
                .idUser(fileInfo.getIdUser())
                .build();
    }

    public FileInfo toEntity() {
        return FileInfo.builder()
                .id(id)
                .name(name)
                .url(url)
                .serviceVersion(serviceVersion)
                .type(type)
                .idParentFolder(idParentFolder)
                .idUser(idUser)
                .path(path)
                .extension(extension)
                .type(type)
                .build();
    }
}
