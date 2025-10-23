package org.hkp.streams2.base.util;

import com.jhlabs.image.PinchFilter;
import com.octo.captcha.CaptchaException;
import com.octo.captcha.CaptchaQuestionHelper;
import com.octo.captcha.component.image.backgroundgenerator.BackgroundGenerator;
import com.octo.captcha.component.image.backgroundgenerator.UniColorBackgroundGenerator;
import com.octo.captcha.component.image.color.RandomListColorGenerator;
import com.octo.captcha.component.image.deformation.ImageDeformation;
import com.octo.captcha.component.image.deformation.ImageDeformationByBufferedImageOp;
import com.octo.captcha.component.image.fontgenerator.FontGenerator;
import com.octo.captcha.component.image.fontgenerator.RandomFontGenerator;
import com.octo.captcha.component.image.textpaster.GlyphsPaster;
import com.octo.captcha.component.image.textpaster.TextPaster;
import com.octo.captcha.component.image.textpaster.glyphsvisitor.GlyphsVisitors;
import com.octo.captcha.component.image.textpaster.glyphsvisitor.OverlapGlyphsUsingShapeVisitor;
import com.octo.captcha.component.image.textpaster.glyphsvisitor.TranslateAllToRandomPointVisitor;
import com.octo.captcha.component.image.textpaster.glyphsvisitor.TranslateGlyphsVerticalRandomVisitor;
import com.octo.captcha.component.image.wordtoimage.WordToImage;
import com.octo.captcha.component.word.FileDictionary;
import com.octo.captcha.component.word.wordgenerator.ComposeDictionaryWordGenerator;
import com.octo.captcha.component.word.wordgenerator.RandomWordGenerator;
import com.octo.captcha.component.word.wordgenerator.WordGenerator;
import com.octo.captcha.image.gimpy.GimpyFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Locale;

public class GimpyFactoryExtends extends GimpyFactory {
    private static final Logger logger = LoggerFactory.getLogger(GimpyFactoryExtends.class);
    private final static WordToImage wordToImage = buildInitialFactories();
    private static final Integer maxLength = 7;
    private static final Integer minLength = 4;

    public GimpyFactoryExtends() {
        this(new RandomWordGenerator(""), wordToImage);
    }

    public GimpyFactoryExtends(WordGenerator generator, WordToImage word2image) {
        super(generator, word2image);
    }

    protected static WordToImage buildInitialFactories() {
        WordGenerator dictionnaryWords = new ComposeDictionaryWordGenerator(new FileDictionary("toddlist"));
        TextPaster randomPaster = new GlyphsPaster(minLength, maxLength, new RandomListColorGenerator(new Color[]{new Color(23, 170, 27), new Color(220, 34, 11), new Color(23, 67, 172)}), new GlyphsVisitors[]{new TranslateGlyphsVerticalRandomVisitor(1.0), new OverlapGlyphsUsingShapeVisitor(3.0), new TranslateAllToRandomPointVisitor()});
        BackgroundGenerator back = new UniColorBackgroundGenerator(200, 70, Color.white);
        FontGenerator shearedFont = new RandomFontGenerator(50, 50, new Font[]{new Font("nyala", 1, 50), new Font("Bell MT", 0, 50), new Font("Credit valley", 1, 50)}, false);
        PinchFilter pinch = new PinchFilter();
        pinch.setAmount(-0.5F);
        pinch.setRadius(70.0F);
        pinch.setAngle(0.19634955F);
        pinch.setCentreX(0.5F);
        pinch.setCentreY(-0.01F);
        pinch.setEdgeAction(1);
        PinchFilter pinch2 = new PinchFilter();
        pinch2.setAmount(-0.6F);
        pinch2.setRadius(70.0F);
        pinch2.setAngle(0.19634955F);
        pinch2.setCentreX(0.3F);
        pinch2.setCentreY(1.01F);
        pinch2.setEdgeAction(1);
        PinchFilter pinch3 = new PinchFilter();
        pinch3.setAmount(-0.6F);
        pinch3.setRadius(70.0F);
        pinch3.setAngle(0.19634955F);
        pinch3.setCentreX(0.8F);
        pinch3.setCentreY(-0.01F);
        pinch3.setEdgeAction(1);
        List<ImageDeformation> textDef = new ArrayList();
        textDef.add(new ImageDeformationByBufferedImageOp(pinch));
        textDef.add(new ImageDeformationByBufferedImageOp(pinch2));
        textDef.add(new ImageDeformationByBufferedImageOp(pinch3));
        return new DeformedComposedWordToImageExtends(false, shearedFont, back, randomPaster, new ArrayList(), new ArrayList(), textDef);
    }

    public Streams2Captcha getImageCaptchaNew(Locale locale, String captchaWord) {
        BufferedImage image = null;

        logger.debug("word: " + captchaWord);

        try {
            image = this.getWordToImage().getImage(String.valueOf(captchaWord));

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(image, "jpg", baos);
            byte[] bytes = baos.toByteArray();
            String s = Base64.getEncoder().encodeToString(bytes);
            logger.debug(s);

        } catch (Throwable var6) {
            throw new CaptchaException(var6);
        }

        Streams2Captcha captcha = new Streams2Captcha(CaptchaQuestionHelper.getQuestion(locale, BUNDLE_QUESTION_KEY), image, captchaWord, true);
        return captcha;
    }

    public static String getWordForCaptcha(int wordLength){
        char[] alphabet = "abcdefghijklmnopqrstuvwxyz".toCharArray();

        StringBuilder word = new StringBuilder();

        for (int i = 0; i < wordLength; i++) {
            SecureRandom random = new SecureRandom();
            int randomInt;
            randomInt = random.nextInt(26);
            char character = alphabet[randomInt];
            word.append(character);
            logger.debug("loop: " + String.valueOf(i));
            logger.debug("password_index: " + String.valueOf(randomInt));
            logger.debug("charater: " + character);
        }

        return String.valueOf(word);
    }
}

