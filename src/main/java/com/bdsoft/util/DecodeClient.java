package com.bdsoft.util;


import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

/**
 * 描述
 *
 * @author
 * @version 1.0
 * @date 2022/07/28 10:27:08
 */
/**
 * 此类用于给数据需求方生成KEY2，key2生成过程如下： 1、传输的数据加密使用DES，密钥为在DesUtils中确定。
 * 2、要解密，则必须使用相同的密钥，但此密钥不提供给数据需求方。 3、提供给数据需求方的是将密钥通过移位操作加密后的结果，移位加密算法为Move类。
 * 4、移动的位数，根据给数据需求方提供的key2进行计算获得。
 */
public class DecodeClient {
    // 加密移位参照
    private static final String STR_AZ = "p0qmMnsxPQBJEY4rNRSvoWCK3ygwUVOu8ADHIbj7ef1926zcXTFGktaLZ5dhi";// 混淆码

    public static void main(String[] args) throws IOException, Exception {
        // 反馈json中的结果,askData(用户连接码),mskey(json返回内容中的消息key),content（消息内容）

    }

    //根据spl字符，将str字符串拆分为数组，比split效率稍高
    public static String[] splitToArray(String str, String spl) {
        if (str == null) {
            return null;
        }
        if (spl == null || "".equals(spl) || str.length() <= 1) {
            return new String[] { str };
        }
        List<String> stringList = new LinkedList<String>();
        int index = 0, offset = 0;
        while ((index = str.indexOf(spl, index + 1)) != -1) {
            stringList.add(str.substring(offset, index));
            offset = index + 1;
        }
        // 最后一个元素
        stringList.add(str.substring(offset));
        return stringList.toArray(new String[stringList.size()]);
    }

    /**
     *
     * @param askData 用户的的连接码
     * @param key     从返回结果中获取的文件解密key,由于需要从URL传输，因此使用base64转码
     * @param msg     加过密的消息,由于需要从URL传输，因此使用base64转码
     * @return
     * @throws IOException
     * @throws Exception
     */
    public static String decryptMsgContent(String askData, String key, String msg) throws IOException, Exception {
        //使用解析后的key，对消息进行解密
        return DecodeUtils.decrypt(decryptMsg(askData, key), msg);
    }

    //根据用户连接码将数据内容中的key进行解密，解析出真正的消息加密key
    public static String decryptMsg(String ask, String msg) throws IOException, Exception {
        // 使用BASE64和DES解密出字符串，根据解析出的字符串做移位解密
        String tem = DecodeUtils.decrypt(ask, msg);
        //解析出的字符串l做为分隔符，分隔符后表示移位数
        String[] tarry = splitToArray(tem, "l");
        //使用解析出的key，做移位加解密
        return decrypt(tarry[0], Integer.valueOf(tarry[1]));
    }

    // 移位解密
    private static String decrypt(String s, int mov) {
        if (mov > STR_AZ.length() - 1) {
            mov = mov % (STR_AZ.length() - 1);
        }
        StringBuffer ssde = new StringBuffer();
        for (int i = 0; i < s.length(); i++) {
            char tempi = s.charAt(i);
            for (int j = 0; j < STR_AZ.length(); j++) {
                if (tempi == STR_AZ.charAt(j)) {
                    if ((j - mov) < 0) {
                        int z = STR_AZ.length() + (j - mov);
                        ssde.append(STR_AZ.charAt(z));
                    } else {
                        ssde.append(STR_AZ.charAt(j - mov));
                    }
                }
            }
        }
        return ssde.toString();
    }
}
