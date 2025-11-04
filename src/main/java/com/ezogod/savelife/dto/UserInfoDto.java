package com.ezogod.savelife.dto;

import com.ezogod.savelife.entity.UserInfo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserInfoDto {

    private String id;

    private String name;

    private String email;

    private String nickname;

    public static UserInfoDto fromEntity(UserInfo entity) {
        return UserInfoDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .email(entity.getEmail())
                .nickname(entity.getNickname())
                .build();
    }

    public UserInfo toEntity() {
        return UserInfo.builder()
                .id(id)
                .email(email)
                .nickname(nickname)
                .name(name)
                .build();
    }
}
