package com.bdsoft.qiAnAn.util;

import cn.hutool.core.lang.Console;
import cn.hutool.crypto.asymmetric.KeyType;
import cn.hutool.crypto.asymmetric.RSA;
import org.apache.commons.codec.binary.Base64;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.PrivateKey;


public class RSAUtils {
    //    公钥
    static String publicKeyStr = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCFppmAlO7IwnAU7DGLBT5od7lf5psFSAFjizmYmeQ0MapEsX1l2u3GGnBg9EWNtFpBfKICx7SOSx+93wsPNXvjaU2Gtrb/d4+ku5gRG1PsKcquPDogYt3CcJhaD+xC+TpU6OLd0GdPZ+7EChKf15AHJZ8H1M7r6tBGTJiw+OMYmwIDAQAB";
    //    私钥
    static String privateKeyStr = "xxxxxxxxxx";

    public static final RSA rsa = new RSA(null, publicKeyStr);

    /**
     * 公钥加密
     *
     * @param str
     * @return
     */
    public static String encryptAsPublicKey(String str) {
        return rsa.encryptBase64(str, KeyType.PublicKey);
    }

    /**
     * 私钥解密
     *
     * @param str
     * @return
     */
    public static String decryptAsPrivateKey(String str) {
        return rsa.decryptStr(str, KeyType.PrivateKey);
    }

    /**
     * 私钥加密
     *
     * @param str
     * @return
     */
    public static String encryptAsPrivateKey(String str) {
        return rsa.encryptBase64(str, KeyType.PrivateKey);
    }

    /**
     * 公钥解密
     *
     * @param str
     * @return
     */
    public static String decryptAsPublicKey(String str) {
        return rsa.decryptStr(str, KeyType.PublicKey);
    }

    public static void main(String[] args) throws UnsupportedEncodingException {

        String s = "{\"id\": \"123\",\"code\": \"市XX局\"}";
        System.out.println("原始数据===" + s);
        //公钥加密
        String public_encryptStr = encryptAsPublicKey(s);
        System.out.println("公钥加密===" + public_encryptStr);
        //公钥解密
        String s1 = decryptAsPublicKey("");
        System.out.println("公钥解密==="+s1);
//        //私钥解密
//        String private_decryptStr = decryptAsPrivateKey(public_encryptStr);
//        System.out.println("私钥解密===" + private_decryptStr);
    }
}
