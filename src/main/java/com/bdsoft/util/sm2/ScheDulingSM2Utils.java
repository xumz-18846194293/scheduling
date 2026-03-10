package com.bdsoft.util.sm2;
import com.bdsoft.qiAnAn.util.guomi.Cipher;
import com.bdsoft.qiAnAn.util.guomi.SM2;
import com.bdsoft.qiAnAn.util.guomi.Util;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.math.ec.ECPoint;

import java.io.IOException;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

/**
 * SM2国密加解密工具
 */
public class ScheDulingSM2Utils {
    // 国密规范正式私钥
    private static final String prik = "00890974482789203F51CD64EF46C94AF51D9649F906FB9613A9B3E66E5BCB6458";
    // 国密规范正式公钥
    private static final String pubk = "04DC9F4D78F5302D483482E3557C2B0F335B23922CA2BECB53CA2840800EF662774969470FD931616BD6BF38CE9B6FDA774171114088E7C0E141082101321B78D1";

    /**
     * 生成随机密钥对
     */
    public static void generateKeyPair() {
        SM2 sm2 = SM2.Instance();
        AsymmetricCipherKeyPair key = sm2.ecc_key_pair_generator.generateKeyPair();
        ECPrivateKeyParameters ecpriv = (ECPrivateKeyParameters) key.getPrivate();
        ECPublicKeyParameters ecpub = (ECPublicKeyParameters) key.getPublic();
        BigInteger privateKey = ecpriv.getD();
        ECPoint publicKey = ecpub.getQ();

        System.out.println("公钥: " + Util.byteToHex(publicKey.getEncoded()));
        System.out.println("私钥: " + Util.byteToHex(privateKey.toByteArray()));
    }

    /**
     * 获取当前使用的公钥
     */
    public static String getPublicKey() {
        return pubk;
    }

    /**
     * 获取当前使用的私钥
     */
    public static String getPrivateKey() {
        return prik;
    }

    /**
     * 数据加密（字节数组输入，十六进制字符串输出）
     */
    public static String encrypt(byte[] data) throws IOException {
        byte[] publicKey = Util.hexToByte(pubk);
        if (data == null || data.length == 0) {
            return null;
        }

        byte[] source = new byte[data.length];
        System.arraycopy(data, 0, source, 0, data.length);

        Cipher cipher = new Cipher();
        SM2 sm2 = SM2.Instance();
        ECPoint userKey = sm2.ecc_curve.decodePoint(publicKey);

        ECPoint c1 = cipher.Init_enc(sm2, userKey);
        cipher.Encrypt(source);
        byte[] c3 = new byte[32];
        cipher.Dofinal(c3);

        // C1 C2 C3拼装成加密字串
        return Util.byteToHex(c1.getEncoded()) + Util.byteToHex(source) + Util.byteToHex(c3);
    }

    /**
     * 数据解密（十六进制字符串输入，字节数组输出）
     */
    public static byte[] decrypt(String encryptedDataHex) throws IOException {
        if (encryptedDataHex == null || encryptedDataHex.isEmpty()) {
            return null;
        }
        return decrypt(Util.hexToByte(encryptedDataHex));
    }

    /**
     * 数据解密（字节数组输入，字节数组输出）
     */
    public static byte[] decrypt(byte[] encryptedData) throws IOException {
        byte[] privateKey = Util.hexToByte(prik);
        if (encryptedData == null || encryptedData.length == 0) {
            return null;
        }

        // 加密字节数组转换为十六进制的字符串
        String data = Util.byteToHex(encryptedData);

        // 分解加密字串
        // C1 = C1标志位2位 + C1实体部分128位 = 130个十六进制字符
        // C3 = C3实体部分64位 = 64个十六进制字符
        // C2 = 总长度 - C1长度 - C2长度
        byte[] c1Bytes = Util.hexToByte(data.substring(0, 130));
        int c2Len = encryptedData.length - 97;
        byte[] c2 = Util.hexToByte(data.substring(130, 130 + 2 * c2Len));
        byte[] c3 = Util.hexToByte(data.substring(130 + 2 * c2Len, 194 + 2 * c2Len));

        SM2 sm2 = SM2.Instance();
        BigInteger userD = new BigInteger(1, privateKey);

        // 通过C1实体字节来生成ECPoint
        ECPoint c1 = sm2.ecc_curve.decodePoint(c1Bytes);
        Cipher cipher = new Cipher();
        cipher.Init_dec(userD, c1);
        cipher.Decrypt(c2);
        cipher.Dofinal(c3);

        // 返回解密结果
        return c2;
    }

    /**
     * 字符串加密（UTF-8编码，返回十六进制字符串）
     */
    public static String encryptString(String plainText) throws IOException {
        if (plainText == null) {
            return null;
        }
        return encrypt(plainText.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 字符串解密（十六进制字符串输入，UTF-8解码）
     */
    public static String decryptString(String encryptedTextHex) throws IOException {
        if (encryptedTextHex == null) {
            return null;
        }
        byte[] decryptedBytes = decrypt(encryptedTextHex);
        if (decryptedBytes == null) {
            return null;
        }
        return new String(decryptedBytes, StandardCharsets.UTF_8);
    }

    /**
     * 字符串加密（UTF-8编码，返回Base64字符串）
     */
    public static String encryptStringToBase64(String plainText) throws IOException {
        if (plainText == null) {
            return null;
        }
        String hexResult = encrypt(plainText.getBytes(StandardCharsets.UTF_8));
        if (hexResult == null) {
            return null;
        }
        // 将十六进制字符串转换为字节数组，再编码为Base64
        byte[] bytes = Util.hexToByte(hexResult);
        return Base64.getEncoder().encodeToString(bytes);
    }

    /**
     * 字符串解密（Base64字符串输入，UTF-8解码）
     */
    public static String decryptStringFromBase64(String encryptedTextBase64) throws IOException {
        if (encryptedTextBase64 == null) {
            return null;
        }
        // 将Base64字符串解码为字节数组
        byte[] encryptedBytes = Base64.getDecoder().decode(encryptedTextBase64);
        byte[] decryptedBytes = decrypt(encryptedBytes);
        if (decryptedBytes == null) {
            return null;
        }
        return new String(decryptedBytes, StandardCharsets.UTF_8);
    }

    /**
     * 验证加密解密功能
     */
    public static boolean verifyEncryption() {
        try {
            String testText = "测试数据123ABC!@#";
            String encryptedHex = encryptString(testText);
            String decryptedText = decryptString(encryptedHex);
            return testText.equals(decryptedText);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 主方法 - 测试示例
     */
    public static void main(String[] args) {
        try {
//            System.out.println("=== SM2加解密工具测试 ===");
//            System.out.println("公钥: " + getPublicKey());
//            System.out.println("私钥: " + getPrivateKey());
//
            // 测试1: 基本字符串加解密
            System.out.println("\n--- 测试1: 基本字符串加解密 ---");
            String originalText = "23088219960719147X";
            System.out.println("原始文本: " + originalText);
//
            String encryptedHex = encryptString(originalText);
            System.out.println("加密结果(Hex): " + encryptedHex);

            String decryptedText = decryptString(encryptedHex);
            System.out.println("解密结果: " + decryptedText);
//            System.out.println("加解密验证: " + (originalText.equals(decryptedText) ? "成功" : "失败"));
//
//            // 测试2: Base64格式加解密
//            System.out.println("\n--- 测试2: Base64格式加解密 ---");
//            String encryptedBase64 = encryptStringToBase64(originalText);
//            System.out.println("加密结果(Base64): " + encryptedBase64);
//
//            String decryptedFromBase64 = decryptStringFromBase64(encryptedBase64);
//            System.out.println("解密结果: " + decryptedFromBase64);
//            System.out.println("加解密验证: " + (originalText.equals(decryptedFromBase64) ? "成功" : "失败"));
//
//            // 测试3: 特殊字符测试
//            System.out.println("\n--- 测试3: 特殊字符测试 ---");
//            String specialText = "特殊字符: 中文测试，!@#$%^&*()_+{}|:\"<>?~`";
//            System.out.println("原始文本: " + specialText);
//
//            String specialEncrypted = encryptString(specialText);
//            String specialDecrypted = decryptString(specialEncrypted);
//            System.out.println("解密结果: " + specialDecrypted);
//            System.out.println("验证结果: " + (specialText.equals(specialDecrypted) ? "成功" : "失败"));
//
//            // 测试4: 空值测试
//            System.out.println("\n--- 测试4: 空值测试 ---");
//            System.out.println("空字符串加密: " + encryptString(""));
//            System.out.println("null值加密: " + encryptString(null));
//
//            // 测试5: 验证功能
//            System.out.println("\n--- 测试5: 自动验证 ---");
//            System.out.println("加解密功能验证: " + (verifyEncryption() ? "通过" : "失败"));

            // 如果需要生成新密钥对
//             generateKeyPair();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}