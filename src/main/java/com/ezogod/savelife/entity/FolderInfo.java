package com.ezogod.savelife.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "folderInfo")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FolderInfo {

    @Id
    private String id;

    private String path; //Full path

    private String idParentFolder; //Can be null = father

    private String idUser;
}
