package com.oplus.anim.model.content;

import android.graphics.Path;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.oplus.anim.EffectiveAnimationComposition;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.animation.LPaint;
import com.oplus.anim.animation.content.Content;
import com.oplus.anim.animation.content.FillContent;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.animation.keyframe.ColorKeyframeAnimation;
import com.oplus.anim.animation.keyframe.DropShadowKeyframeAnimation;
import com.oplus.anim.animation.keyframe.IntegerKeyframeAnimation;
import com.oplus.anim.model.animatable.AnimatableColorValue;
import com.oplus.anim.model.animatable.AnimatableIntegerValue;
import com.oplus.anim.model.layer.BaseLayer;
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

    @Override // com.oplus.anim.model.content.ContentModel
    public final Content toContent(EffectiveAnimationDrawable effectiveAnimationDrawable, EffectiveAnimationComposition effectiveAnimationComposition, BaseLayer baseLayer) {
        FillContent fillContent = new FillContent();
        Path path = new Path();
        fillContent.path = path;
        fillContent.paint = new LPaint(1);
        fillContent.paths = new ArrayList();
        fillContent.layer = baseLayer;
        fillContent.name = getName();
        fillContent.hidden = this.hidden;
        fillContent.effectiveDrawable = effectiveAnimationDrawable;
        if (baseLayer.getBlurEffect() != null) {
            BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = baseLayer.getBlurEffect().getBlurriness().createAnimation();
            fillContent.blurAnimation = baseKeyframeAnimationCreateAnimation;
            baseKeyframeAnimationCreateAnimation.addUpdateListener(fillContent);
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
            BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation2 = getColor().createAnimation();
            fillContent.colorAnimation = (ColorKeyframeAnimation) baseKeyframeAnimationCreateAnimation2;
            baseKeyframeAnimationCreateAnimation2.addUpdateListener(fillContent);
            baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
            BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation3 = getOpacity().createAnimation();
            fillContent.opacityAnimation = (IntegerKeyframeAnimation) baseKeyframeAnimationCreateAnimation3;
            baseKeyframeAnimationCreateAnimation3.addUpdateListener(fillContent);
            baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation3);
        }
        VarHandle.storeStoreFence();
        return fillContent;
    }

    public final String toString() {
        return ChangeSize$$ExternalSyntheticOutline0.m(new StringBuilder("ShapeFill{color=, fillEnabled="), this.fillEnabled, '}');
    }
}
