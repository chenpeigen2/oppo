package com.oplus.anim.model.content;

import android.graphics.Paint;
import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import com.oplus.anim.EffectiveAnimationComposition;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.animation.content.Content;
import com.oplus.anim.animation.content.GradientStrokeContent;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.animation.keyframe.GradientColorKeyframeAnimation;
import com.oplus.anim.animation.keyframe.PointKeyframeAnimation;
import com.oplus.anim.model.animatable.AnimatableFloatValue;
import com.oplus.anim.model.animatable.AnimatableGradientColorValue;
import com.oplus.anim.model.animatable.AnimatableIntegerValue;
import com.oplus.anim.model.animatable.AnimatablePointValue;
import com.oplus.anim.model.content.ShapeStroke;
import com.oplus.anim.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GradientStroke implements ContentModel {
    public ShapeStroke.LineCapType capType;
    public AnimatableFloatValue dashOffset;
    public AnimatablePointValue endPoint;
    public AnimatableGradientColorValue gradientColor;
    public GradientType gradientType;
    public boolean hidden;
    public ShapeStroke.LineJoinType joinType;
    public List lineDashPattern;
    public float miterLimit;
    public String name;
    public AnimatableIntegerValue opacity;
    public AnimatablePointValue startPoint;
    public AnimatableFloatValue width;

    public ShapeStroke.LineCapType getCapType() {
        return this.capType;
    }

    public AnimatableFloatValue getDashOffset() {
        return this.dashOffset;
    }

    public AnimatablePointValue getEndPoint() {
        return this.endPoint;
    }

    public AnimatableGradientColorValue getGradientColor() {
        return this.gradientColor;
    }

    public GradientType getGradientType() {
        return this.gradientType;
    }

    public ShapeStroke.LineJoinType getJoinType() {
        return this.joinType;
    }

    public List<AnimatableFloatValue> getLineDashPattern() {
        return this.lineDashPattern;
    }

    public float getMiterLimit() {
        return this.miterLimit;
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

    public AnimatableFloatValue getWidth() {
        return this.width;
    }

    @Override // com.oplus.anim.model.content.ContentModel
    public final Content toContent(EffectiveAnimationDrawable effectiveAnimationDrawable, EffectiveAnimationComposition effectiveAnimationComposition, BaseLayer baseLayer) {
        Paint.Join join;
        Paint.Join join2;
        int iOrdinal = getCapType().ordinal();
        Paint.Cap cap = iOrdinal != 0 ? iOrdinal != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iOrdinal2 = getJoinType().ordinal();
        if (iOrdinal2 == 0) {
            join = Paint.Join.MITER;
        } else if (iOrdinal2 == 1) {
            join = Paint.Join.ROUND;
        } else {
            if (iOrdinal2 != 2) {
                join2 = null;
                GradientStrokeContent gradientStrokeContent = new GradientStrokeContent(effectiveAnimationDrawable, baseLayer, cap, join2, getMiterLimit(), getOpacity(), getWidth(), getLineDashPattern(), getDashOffset());
                gradientStrokeContent.linearGradientCache = new LongSparseArray((Object) null);
                gradientStrokeContent.radialGradientCache = new LongSparseArray((Object) null);
                gradientStrokeContent.boundsRect = new RectF();
                gradientStrokeContent.name = getName();
                gradientStrokeContent.type = getGradientType();
                gradientStrokeContent.hidden = this.hidden;
                gradientStrokeContent.cacheSteps = (int) (effectiveAnimationDrawable.getComposition().getDuration() / 32.0f);
                BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = getGradientColor().createAnimation();
                gradientStrokeContent.colorAnimation = (GradientColorKeyframeAnimation) baseKeyframeAnimationCreateAnimation;
                baseKeyframeAnimationCreateAnimation.addUpdateListener(gradientStrokeContent);
                baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
                BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation2 = getStartPoint().createAnimation();
                gradientStrokeContent.startPointAnimation = (PointKeyframeAnimation) baseKeyframeAnimationCreateAnimation2;
                baseKeyframeAnimationCreateAnimation2.addUpdateListener(gradientStrokeContent);
                baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
                BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation3 = getEndPoint().createAnimation();
                gradientStrokeContent.endPointAnimation = (PointKeyframeAnimation) baseKeyframeAnimationCreateAnimation3;
                baseKeyframeAnimationCreateAnimation3.addUpdateListener(gradientStrokeContent);
                baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation3);
                VarHandle.storeStoreFence();
                return gradientStrokeContent;
            }
            join = Paint.Join.BEVEL;
        }
        join2 = join;
        GradientStrokeContent gradientStrokeContent2 = new GradientStrokeContent(effectiveAnimationDrawable, baseLayer, cap, join2, getMiterLimit(), getOpacity(), getWidth(), getLineDashPattern(), getDashOffset());
        gradientStrokeContent2.linearGradientCache = new LongSparseArray((Object) null);
        gradientStrokeContent2.radialGradientCache = new LongSparseArray((Object) null);
        gradientStrokeContent2.boundsRect = new RectF();
        gradientStrokeContent2.name = getName();
        gradientStrokeContent2.type = getGradientType();
        gradientStrokeContent2.hidden = this.hidden;
        gradientStrokeContent2.cacheSteps = (int) (effectiveAnimationDrawable.getComposition().getDuration() / 32.0f);
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation4 = getGradientColor().createAnimation();
        gradientStrokeContent2.colorAnimation = (GradientColorKeyframeAnimation) baseKeyframeAnimationCreateAnimation4;
        baseKeyframeAnimationCreateAnimation4.addUpdateListener(gradientStrokeContent2);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation4);
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation22 = getStartPoint().createAnimation();
        gradientStrokeContent2.startPointAnimation = (PointKeyframeAnimation) baseKeyframeAnimationCreateAnimation22;
        baseKeyframeAnimationCreateAnimation22.addUpdateListener(gradientStrokeContent2);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation22);
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation32 = getEndPoint().createAnimation();
        gradientStrokeContent2.endPointAnimation = (PointKeyframeAnimation) baseKeyframeAnimationCreateAnimation32;
        baseKeyframeAnimationCreateAnimation32.addUpdateListener(gradientStrokeContent2);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation32);
        VarHandle.storeStoreFence();
        return gradientStrokeContent2;
    }
}
