package com.qiao.util;

import com.google.zxing.client.j2se.MatrixToImageConfig;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;

/**
 * 二维码构建配置类
 * @author wangzhe
 */
public class QrCodeConfig {

    /**
     * 二维码白色边距
     */
    public int margin = 2;
    /**
     * logo是整个图片的1/5
     */
    public int logoRate = 5;

    public MatrixToImageConfig DEFAULT_CONFIG =  new MatrixToImageConfig();

    public float fontSize=22f;
    public Font font = new Font("宋体", Font.PLAIN, (int)fontSize);

    /**
     * 二维码的宽度和高度。
     */
    public int size = 360;
    /**
     * 整个图片高度
     */
    public int height = 389;

    BufferedImage logo;

    public QrCodeConfig() {
    }
    public void setLogoFile(String logoFile) {
        try {
            logo = ImageIO.read(new File(logoFile));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void setLogoFile(InputStream logoStream) {
        try {
            logo = ImageIO.read(logoStream);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void setFont(String fontFileName) {
        FileInputStream fontInputStream = null;
        try {
            fontInputStream = new FileInputStream(new File(fontFileName));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        this.font = loadFont(fontInputStream,fontSize);
    }
    public void setFont(InputStream fontInputStream) {
        this.font = loadFont(fontInputStream,fontSize);
    }

    public static Font loadFont(InputStream fontInputStream, float fontSize){
        try{
            Font dynamicFont = Font.createFont(Font.TRUETYPE_FONT, fontInputStream);
            Font dynamicFontPt = dynamicFont.deriveFont(fontSize);
            fontInputStream.close();
            return dynamicFontPt;
        }catch(Exception e){
            return new Font("宋体", Font.PLAIN, (int)fontSize);
        }
    }
}
