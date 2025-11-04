package com.ezogod.savelife.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "fileInfo")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FileInfo {

    @Id
    private String id;

    private String name;

    private Long size; //In bytes

    private String path;

    private String extension;

    private String type;

    private String idParentFolder;

    private String url;

    private String serviceVersion;

    private String idUser;
}
