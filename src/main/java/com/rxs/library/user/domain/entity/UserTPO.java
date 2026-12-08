package com.rxs.library.user.domain.entity;

import java.time.Instant;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * 描述 : 用户持久化模型，密码字段仅保存 BCrypt 哈希。
 *
 * @author : renyajun
 * @version : v1
 */
@Data
@Accessors(chain = true)
@TableName("users")
public class UserTPO {
    /** 用户 ID。 */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 用户名。 */
    private String username;

    /** 密码哈希。 */
    @JsonIgnore @ToString.Exclude private String passwordHash;

    /** 创建时间。 */
    private Instant createdAt;

    public UserTPO() {}

    public UserTPO(String username, String passwordHash, Instant createdAt) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.createdAt = createdAt;
    }
}
