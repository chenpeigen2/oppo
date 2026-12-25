package com.airbnb.lottie.model.content;

import android.graphics.Path;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.FillContent;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ColorKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.DropShadowKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.IntegerKeyframeAnimation;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShapeFill implements ContentModel {
    public AnimatableColorValue color;
    public boolean fillEnabled;
    public Path.FillType fillType;
    public boolean hidden;
    public String name;
    public AnimatableIntegerValue opacity;

    public AnimatableColorValue getColor() {
        return this.color;
    }

    public Path.FillType getFillType() {
        return this.fillType;
    }

    public String getName() {
        return this.name;
    }

    public AnimatableIntegerValue getOpacity() {
        return this.opacity;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    public final Content toContent(LottieDrawable lottieDrawable, LottieComposition lottieComposition, BaseLayer baseLayer) {
        FillContent fillContent = new FillContent();
        Path path = new Path();
        fillContent.path = path;
        fillContent.paint = new LPaint(1);
        fillContent.paths = new ArrayList();
        fillContent.layer = baseLayer;
        fillContent.name = getName();
        fillContent.hidden = this.hidden;
        fillContent.lottieDrawable = lottieDrawable;
        if (baseLayer.getBlurEffect() != null) {
            FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation = baseLayer.getBlurEffect().getBlurriness().createAnimation();
            fillContent.blurAnimation = floatKeyframeAnimationCreateAnimation;
            floatKeyframeAnimationCreateAnimation.addUpdateListener(fillContent);
            baseLayer.addAnimation(fillContent.blurAnimation);
        }
        if (baseLayer.getDropShadowEffect() != null) {
            fillContent.dropShadowAnimation = new DropShadowKeyframeAnimation(fillContent, baseLayer, baseLayer.getDropShadowEffect());
        }
        if (getColor() == null || getOpacity() == null) {
            fillContent.colorAnimation = null;
            fillContent.opacityAnimation = null;
        } else {
            path.setFillType(getFillType());
            BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = getColor().createAnimation();
            fillContent.colorAnimation = (ColorKeyframeAnimation) baseKeyframeAnimationCreateAnimation;
            baseKeyframeAnimationCreateAnimation.addUpdateListener(fillContent);
            baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
            BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation2 = getOpacity().createAnimation();
            fillContent.opacityAnimation = (IntegerKeyframeAnimation) baseKeyframeAnimationCreateAnimation2;
            baseKeyframeAnimationCreateAnimation2.addUpdateListener(fillContent);
            baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
        }
        VarHandle.storeStoreFence();
        return fillContent;
    }

    public final String toString() {
        return ChangeSize$$ExternalSyntheticOutline0.m(new StringBuilder("ShapeFill{color=, fillEnabled="), this.fillEnabled, '}');
    }
}
