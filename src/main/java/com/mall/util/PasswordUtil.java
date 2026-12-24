package com.mall.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * 密码摘要工具：对原始口令做加盐 SHA-256，存储与比对均使用摘要值，不在内存/仓库中落明文。
 * 说明：课程演示版本使用固定应用盐；生产环境应改为每用户随机盐，并使用 BCrypt/Argon2 等慢哈希。
 */
public final class PasswordUtil {

    private static final String SALT = "mall-demo-2026#";

    private PasswordUtil() {
    }

    /**
     * 计算口令摘要，返回十六进制字符串；入参为 null 时返回 null。
     */
    public static String hash(String raw) {
        if (raw == null) {
            return null;
        }
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest((SALT + raw).getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 算法不可用", e);
        }
    }

    /**
     * 校验输入口令与已存摘要是否一致；使用恒定时间比较，避免时序侧信道。
     */
    public static boolean matches(String raw, String storedHash) {
        if (raw == null || storedHash == null) {
            return false;
        }
        String inputHash = hash(raw);
        return MessageDigest.isEqual(
                inputHash.getBytes(StandardCharsets.UTF_8),
                storedHash.getBytes(StandardCharsets.UTF_8));
    }
}
