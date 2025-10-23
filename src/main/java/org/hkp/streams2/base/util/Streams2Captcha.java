package org.hkp.streams2.base.util;

import com.octo.captcha.image.ImageCaptcha;

import java.awt.image.BufferedImage;

public class Streams2Captcha extends ImageCaptcha {

    private String response;
    private boolean caseSensitive;


    protected Streams2Captcha(String question, BufferedImage challenge, String response, boolean caseSensitive) {
        super(question, challenge);
        this.response = response;
        this.caseSensitive = caseSensitive;
    }

    @Override
    public Boolean validateResponse(Object o) {
        return null;
    }

    public String getResponse(){
        return this.response;
    }
}