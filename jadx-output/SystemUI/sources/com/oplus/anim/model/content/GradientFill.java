package com.oplus.anim.model.content;

import android.graphics.Path;
import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import com.oplus.anim.EffectiveAnimationComposition;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.animation.LPaint;
import com.oplus.anim.animation.content.Content;
import com.oplus.anim.animation.content.GradientFillContent;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.animation.keyframe.DropShadowKeyframeAnimation;
import com.oplus.anim.animation.keyframe.GradientColorKeyframeAnimation;
import com.oplus.anim.animation.keyframe.IntegerKeyframeAnimation;
import com.oplus.anim.animation.keyframe.PointKeyframeAnimation;
import com.oplus.anim.model.animatable.AnimatableGradientColorValue;
import com.oplus.anim.model.animatable.AnimatableIntegerValue;
import com.oplus.anim.model.animatable.AnimatablePointValue;
import com.oplus.anim.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GradientFill implements ContentModel {
    public AnimatablePointValue endPoint;
    public Path.FillType fillType;
    public AnimatableGradientColorValue gradientColor;
    public GradientType gradientType;
    public boolean hidden;
    public String name;
    public AnimatableIntegerValue opacity;
    public AnimatablePointValue startPoint;

    public AnimatablePointValue getEndPoint() {
        return this.endPoint;
    }

    public Path.FillType getFillType() {
        return this.fillType;
    }

    public AnimatableGradientColorValue getGradientColor() {
        return this.gradientColor;
    }

    public GradientType getGradientType() {
        return this.gradientType;
    }

    public String getName() {
        return this.name;
    }

    public AnimatableIntegerValue getOpacity() {
        return this.opacity;
    }

    public AnimatablePointValue getStartPoint() {
        return this.startPoint;
    }

    @Override // com.oplus.anim.model.content.ContentModel
    public final Content toContent(EffectiveAnimationDrawable effectiveAnimationDrawable, EffectiveAnimationComposition effectiveAnimationComposition, BaseLayer baseLayer) {
        GradientFillContent gradientFillContent = new GradientFillContent();
        gradientFillContent.linearGradientCache = new LongSparseArray((Object) null);
        gradientFillContent.radialGradientCache = new LongSparseArray((Object) null);
        Path path = new Path();
        gradientFillContent.path = path;
        gradientFillContent.paint = new LPaint(1);
        gradientFillContent.boundsRect = new RectF();
        gradientFillContent.paths = new ArrayList();
        gradientFillContent.blurMaskFilterRadius = 0.0f;
        gradientFillContent.layer = baseLayer;
        gradientFillContent.name = getName();
        gradientFillContent.hidden = this.hidden;
        gradientFillContent.effectiveDrawable = effectiveAnimationDrawable;
        gradientFillContent.type = getGradientType();
        path.setFillType(getFillType());
        gradientFillContent.cacheSteps = (int) (effectiveAnimationComposition.getDuration() / 32.0f);
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = getGradientColor().createAnimation();
        gradientFillContent.colorAnimation = (GradientColorKeyframeAnimation) baseKeyframeAnimationCreateAnimation;
        baseKeyframeAnimationCreateAnimation.addUpdateListener(gradientFillContent);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation2 = getOpacity().createAnimation();
        gradientFillContent.opacityAnimation = (IntegerKeyframeAnimation) baseKeyframeAnimationCreateAnimation2;
        baseKeyframeAnimationCreateAnimation2.addUpdateListener(gradientFillContent);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation3 = getStartPoint().createAnimation();
        gradientFillContent.startPointAnimation = (PointKeyframeAnimation) baseKeyframeAnimationCreateAnimation3;
        baseKeyframeAnimationCreateAnimation3.addUpdateListener(gradientFillContent);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation3);
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation4 = getEndPoint().createAnimation();
        gradientFillContent.endPointAnimation = (PointKeyframeAnimation) baseKeyframeAnimationCreateAnimation4;
        baseKeyframeAnimationCreateAnimation4.addUpdateListener(gradientFillContent);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation4);
        if (baseLayer.getBlurEffect() != null) {
            BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation5 = baseLayer.getBlurEffect().getBlurriness().createAnimation();
            gradientFillContent.blurAnimation = baseKeyframeAnimationCreateAnimation5;
            baseKeyframeAnimationCreateAnimation5.addUpdateListener(gradientFillContent);
            baseLayer.addAnimation(gradientFillContent.blurAnimation);
        }
        if (baseLayer.getDropShadowEffect() == null) {
            VarHandle.storeStoreFence();
            return gradientFillContent;
        }
        gradientFillContent.dropShadowAnimation = new DropShadowKeyframeAnimation(gradientFillContent, baseLayer, baseLayer.getDropShadowEffect());
        VarHandle.storeStoreFence();
        return gradientFillContent;
    }
}
