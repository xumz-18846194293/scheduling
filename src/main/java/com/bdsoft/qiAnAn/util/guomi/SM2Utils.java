package com.bdsoft.qiAnAn.util.guomi;

import com.bdsoft.qiAnAn.model.GxyhzgModel;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.math.ec.ECPoint;

import java.io.IOException;
import java.math.BigInteger;

public class SM2Utils {
    //生成随机秘钥对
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

    // 国密规范正式私钥
    private static String prik = "";
    // 国密规范正式公钥
    private static String pubk = "04378F662BCED89C8587C08E1D5AE0E5E77EBD94166CCB3F05D5FB28A239488B9BEC42651CBCA4224708E6E549D8B00D1B7564CCB25E81800A6A6875689DDBDECF";

    //数据加密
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

//      System.out.println("C1 " + Util.byteToHex(c1.getEncoded()));
//      System.out.println("C2 " + Util.byteToHex(source));
//      System.out.println("C3 " + Util.byteToHex(c3));
        //C1 C2 C3拼装成加密字串
        return Util.byteToHex(c1.getEncoded()) + Util.byteToHex(source) + Util.byteToHex(c3);

    }

    //数据解密
    public static byte[] decrypt(byte[] encryptedData) throws IOException {
        byte[] privateKey = Util.hexToByte(prik);
        if (encryptedData == null || encryptedData.length == 0) {
            return null;
        }
        //加密字节数组转换为十六进制的字符串 长度变为encryptedData.length * 2
        String data = Util.byteToHex(encryptedData);
        /***分解加密字串
         * （C1 = C1标志位2位 + C1实体部分128位 = 130）
         * （C3 = C3实体部分64位  = 64）
         * （C2 = encryptedData.length * 2 - C1长度  - C2长度）
         */
        byte[] c1Bytes = Util.hexToByte(data.substring(0, 130));
        int c2Len = encryptedData.length - 97;
        byte[] c2 = Util.hexToByte(data.substring(130, 130 + 2 * c2Len));
        byte[] c3 = Util.hexToByte(data.substring(130 + 2 * c2Len, 194 + 2 * c2Len));

        SM2 sm2 = SM2.Instance();
        BigInteger userD = new BigInteger(1, privateKey);

        //通过C1实体字节来生成ECPoint
        ECPoint c1 = sm2.ecc_curve.decodePoint(c1Bytes);
        Cipher cipher = new Cipher();
        cipher.Init_dec(userD, c1);
        cipher.Decrypt(c2);
        cipher.Dofinal(c3);

        //返回解密结果
        return c2;
    }

    public static void main(String[] args) throws Exception {
//        String plainText = "{\"name\": \"杜x\",\"idcard\": \"41150319xxxxxx\"}";
//        byte[] sourceData = plainText.getBytes();

        /**
         *  由于私钥并不对外提供，如果需要进行加密解密测试可以自行使用generateKeyPair()生成的秘钥暂时替代
         */
        generateKeyPair();
        String ss = "AA";
        String cipherText = SM2Utils.encrypt(ss.getBytes());
        System.out.println("加密: " + cipherText);
//        String plainText = new String(SM2Utils.decrypt(Util.hexToByte(cipherText)));
//        System.out.println("解密:" + plainText);
        GxyhzgModel m = new GxyhzgModel();
        m.setCheckItemId("b160ba7dc079429bb86fe45e1dc044a0");
        m.setRectifyStatus("0");
        m.setChecklistId("b0418ff243e24804a92b041dc785d259");
        m.setSourceCode("3");
        m.setSourceName("市交通委");
        ObjectMapper objectMapper = new ObjectMapper();
        String mStr = objectMapper.writeValueAsString(m);
        String cipherText1 = SM2Utils.encrypt(mStr.getBytes());
        System.out.println("加密: " + cipherText1);
//        String plainText1 = new String(SM2Utils.decrypt(Util.hexToByte(cipherText1)));
//        System.out.println("解密:" + plainText1);

    }
}
