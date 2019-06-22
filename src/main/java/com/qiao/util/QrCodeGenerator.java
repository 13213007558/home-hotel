package com.qiao.util;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 二维码图片构建类
 * @author wangzhe
 */
public class QrCodeGenerator {

    QrCodeConfig qrCodeConfig;

    private String charset;
    private String content;
    private String label;

    /**
     * 构建的二维码图片对象
     */
    private BufferedImage image;

    public QrCodeGenerator(QrCodeConfig qrCodeConfig) {
        this.qrCodeConfig = qrCodeConfig;
    }

    public QrCodeGenerator setLabel(String label) {
        this.label = label;
        return this;
    }

    public QrCodeGenerator setContent(String content) {
        this.content = content;
        this.charset = "UTF-8";
        return this;
    }

    public QrCodeGenerator setContent(String content, String charset) {
        this.content = content;
        this.charset = charset;
        return this;
    }

    public BufferedImage build(){
        try {
            initImage().buildQrCode().drawLabel();
            return image;
        } catch (WriterException e) {
            throw new NullPointerException("qrcode build failed");
        } catch (IOException e) {
            throw new NullPointerException("qrcode build failed");
        }
    }

    private QrCodeGenerator buildQrCode() throws WriterException {
        if(Objects.isNull(this.content)){
            throw new NullPointerException("content is null");
        }
        Map<EncodeHintType, Object> hints = new HashMap<>(2);
        hints.put(EncodeHintType.CHARACTER_SET, charset);
        hints.put(EncodeHintType.MARGIN, qrCodeConfig.margin);
        hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
        BitMatrix bitMatrix = new MultiFormatWriter().encode(this.content,
                BarcodeFormat.QR_CODE, qrCodeConfig.size, qrCodeConfig.size, hints);
        BufferedImage qrcode = MatrixToImageWriter.toBufferedImage(bitMatrix, qrCodeConfig.DEFAULT_CONFIG);
        Graphics2D g = image.createGraphics();
        g.drawImage(qrcode.getScaledInstance(qrCodeConfig.size,qrCodeConfig.size,Image.SCALE_FAST),0,0,null);
        g.dispose();
        image.flush();
        return this;
    }

    private QrCodeGenerator drawLogo() throws IOException{
        if(Objects.isNull(qrCodeConfig.logo)){
            return this;
        }
        Graphics2D g = image.createGraphics();

        int logoWidth = qrCodeConfig.size/qrCodeConfig.logoRate;
        int logoHeight = qrCodeConfig.size/qrCodeConfig.logoRate;
        int logoX = (qrCodeConfig.size - logoWidth )/2;
        int logoY = (qrCodeConfig.size - logoHeight )/2;

        g.drawImage(qrCodeConfig.logo.getScaledInstance(logoWidth, logoHeight, Image.SCALE_SMOOTH), logoX, logoY, null);

        g.dispose();
        image.flush() ;
        return this ;
    }

    private QrCodeGenerator drawLabel() throws IOException{
        int size = qrCodeConfig.size;

        Graphics2D g = image.createGraphics();
        g.setColor(Color.WHITE);
        g.fillRect(0,size,size,image.getHeight()-size);

        g.setColor(Color.BLACK);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        g.setFont(qrCodeConfig.font);
        int x=size/2-g.getFontMetrics().stringWidth(this.label)/2;
        int y=(int)(qrCodeConfig.size+qrCodeConfig.fontSize/2);
        g.drawString(this.label, x, y);

        g.dispose();
        image.flush() ;
        return this;
    }

    private QrCodeGenerator initImage(){
        image = new BufferedImage(qrCodeConfig.size,qrCodeConfig.height,BufferedImage.TYPE_INT_RGB);
        return this;

    }

}
