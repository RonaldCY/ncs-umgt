package org.hkp.streams2.base.util;

import com.octo.captcha.component.image.backgroundgenerator.BackgroundGenerator;
import com.octo.captcha.component.image.deformation.ImageDeformation;
import com.octo.captcha.component.image.fontgenerator.FontGenerator;
import com.octo.captcha.component.image.textpaster.TextPaster;
import com.octo.captcha.component.image.wordtoimage.DeformedComposedWordToImage;

import java.util.List;

public class DeformedComposedWordToImageExtends extends DeformedComposedWordToImage {
    private static final Integer maxLength = 7;
    private static final Integer minLength = 4;

    public DeformedComposedWordToImageExtends(FontGenerator fontGenerator, BackgroundGenerator background, TextPaster textPaster, ImageDeformation backgroundDeformation, ImageDeformation textDeformation, ImageDeformation finalDeformation) {
        super(fontGenerator, background, textPaster, backgroundDeformation, textDeformation, finalDeformation);
    }

    public DeformedComposedWordToImageExtends(FontGenerator fontGenerator, BackgroundGenerator background, TextPaster textPaster, List<ImageDeformation> backgroundDeformations, List<ImageDeformation> textDeformations, List<ImageDeformation> finalDeformations) {
        super(fontGenerator, background, textPaster, backgroundDeformations, textDeformations, finalDeformations);
    }

    public DeformedComposedWordToImageExtends(boolean manageFontByCharacter, FontGenerator fontGenerator, BackgroundGenerator background, TextPaster textPaster, List<ImageDeformation> backgroundDeformations, List<ImageDeformation> textDeformations, List<ImageDeformation> finalDeformations) {
        super(manageFontByCharacter, fontGenerator, background, textPaster, backgroundDeformations, textDeformations, finalDeformations);
    }


    public int getMaxAcceptedWordLength() {
        return maxLength;
    }


    public int getMinAcceptedWordLength() {
        return minLength;
    }
}
