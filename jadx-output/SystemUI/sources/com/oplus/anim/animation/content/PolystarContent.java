package com.oplus.anim.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.EffectiveAnimationProperty;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.animation.keyframe.FloatKeyframeAnimation;
import com.oplus.anim.model.KeyPath;
import com.oplus.anim.model.content.PolystarShape;
import com.oplus.anim.model.content.ShapeTrimPath;
import com.oplus.anim.utils.MiscUtils;
import com.oplus.anim.value.EffectiveValueCallback;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PolystarContent implements PathContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {
    public EffectiveAnimationDrawable effectiveDrawable;
    public boolean hidden;
    public FloatKeyframeAnimation innerRadiusAnimation;
    public FloatKeyframeAnimation innerRoundednessAnimation;
    public boolean isPathValid;
    public boolean isReversed;
    public String name;
    public FloatKeyframeAnimation outerRadiusAnimation;
    public FloatKeyframeAnimation outerRoundednessAnimation;
    public Path path;
    public FloatKeyframeAnimation pointsAnimation;
    public BaseKeyframeAnimation positionAnimation;
    public FloatKeyframeAnimation rotationAnimation;
    public CompoundTrimPathContent trimPaths;
    public PolystarShape.Type type;

    @Override // com.oplus.anim.model.KeyPathElement
    public final void addValueCallback(EffectiveValueCallback effectiveValueCallback, Object obj) {
        FloatKeyframeAnimation floatKeyframeAnimation;
        FloatKeyframeAnimation floatKeyframeAnimation2;
        if (obj == EffectiveAnimationProperty.POLYSTAR_POINTS) {
            this.pointsAnimation.setValueCallback(effectiveValueCallback);
            return;
        }
        if (obj == EffectiveAnimationProperty.POLYSTAR_ROTATION) {
            this.rotationAnimation.setValueCallback(effectiveValueCallback);
            return;
        }
        if (obj == EffectiveAnimationProperty.POSITION) {
            this.positionAnimation.setValueCallback(effectiveValueCallback);
            return;
        }
        if (obj == EffectiveAnimationProperty.POLYSTAR_INNER_RADIUS && (floatKeyframeAnimation2 = this.innerRadiusAnimation) != null) {
            floatKeyframeAnimation2.setValueCallback(effectiveValueCallback);
            return;
        }
        if (obj == EffectiveAnimationProperty.POLYSTAR_OUTER_RADIUS) {
            this.outerRadiusAnimation.setValueCallback(effectiveValueCallback);
            return;
        }
        if (obj == EffectiveAnimationProperty.POLYSTAR_INNER_ROUNDEDNESS && (floatKeyframeAnimation = this.innerRoundednessAnimation) != null) {
            floatKeyframeAnimation.setValueCallback(effectiveValueCallback);
        } else if (obj == EffectiveAnimationProperty.POLYSTAR_OUTER_ROUNDEDNESS) {
            this.outerRoundednessAnimation.setValueCallback(effectiveValueCallback);
        }
    }

    @Override // com.oplus.anim.animation.content.PathContent, com.oplus.anim.animation.content.Content, com.oplus.anim.animation.content.DrawingContent
    public String getName() {
        return this.name;
    }

    @Override // com.oplus.anim.animation.content.PathContent
    public Path getPath() {
        float f;
        float f2;
        float fCos;
        float fSin;
        float f3;
        float f4;
        double d;
        float f5;
        double d2;
        float f6;
        double d3;
        float f7;
        float f8;
        float f9;
        float f10;
        double d4;
        double d5;
        BaseKeyframeAnimation baseKeyframeAnimation = this.positionAnimation;
        FloatKeyframeAnimation floatKeyframeAnimation = this.outerRadiusAnimation;
        FloatKeyframeAnimation floatKeyframeAnimation2 = this.outerRoundednessAnimation;
        FloatKeyframeAnimation floatKeyframeAnimation3 = this.rotationAnimation;
        FloatKeyframeAnimation floatKeyframeAnimation4 = this.pointsAnimation;
        boolean z = this.isPathValid;
        Path path = this.path;
        if (z) {
            return path;
        }
        path.reset();
        if (this.hidden) {
            this.isPathValid = true;
            return this.path;
        }
        int iOrdinal = this.type.ordinal();
        if (iOrdinal == 0) {
            float fFloatValue = ((Float) floatKeyframeAnimation4.getValue()).floatValue();
            double radians = Math.toRadians((floatKeyframeAnimation3 != null ? ((Float) floatKeyframeAnimation3.getValue()).floatValue() : 0.0d) - 90.0d);
            double d6 = fFloatValue;
            float f11 = (float) (6.283185307179586d / d6);
            if (this.isReversed) {
                f11 *= -1.0f;
            }
            float f12 = f11 / 2.0f;
            float f13 = fFloatValue - ((int) fFloatValue);
            if (f13 != 0.0f) {
                radians += (1.0f - f13) * f12;
            }
            float fFloatValue2 = ((Float) floatKeyframeAnimation.getValue()).floatValue();
            float fFloatValue3 = ((Float) this.innerRadiusAnimation.getValue()).floatValue();
            FloatKeyframeAnimation floatKeyframeAnimation5 = this.innerRoundednessAnimation;
            float fFloatValue4 = floatKeyframeAnimation5 != null ? ((Float) floatKeyframeAnimation5.getValue()).floatValue() / 100.0f : 0.0f;
            float fFloatValue5 = floatKeyframeAnimation2 != null ? ((Float) floatKeyframeAnimation2.getValue()).floatValue() / 100.0f : 0.0f;
            if (f13 != 0.0f) {
                float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(fFloatValue2, fFloatValue3, f13, fFloatValue3);
                double d7 = radians;
                f2 = fFloatValue5;
                double d8 = fM;
                f = 2.0f;
                f5 = fM;
                fCos = (float) (Math.cos(d7) * d8);
                float fSin2 = (float) (d8 * Math.sin(d7));
                this.path.moveTo(fCos, fSin2);
                f3 = f13;
                fSin = fSin2;
                f4 = fFloatValue2;
                d = ((f11 * f13) / 2.0f) + d7;
            } else {
                double d9 = radians;
                f = 2.0f;
                f2 = fFloatValue5;
                double d10 = fFloatValue2;
                fCos = (float) (Math.cos(d9) * d10);
                fSin = (float) (d10 * Math.sin(d9));
                this.path.moveTo(fCos, fSin);
                f3 = f13;
                f4 = fFloatValue2;
                d = f12 + d9;
                f5 = 0.0f;
            }
            double dCeil = Math.ceil(d6) * 2.0d;
            double d11 = d;
            boolean z2 = false;
            float f14 = fCos;
            int i = 0;
            while (true) {
                double d12 = i;
                if (d12 >= dCeil) {
                    break;
                }
                float f15 = z2 ? f4 : fFloatValue3;
                if (f5 == 0.0f || d12 != dCeil - 2.0d) {
                    d2 = d12;
                    f6 = f12;
                } else {
                    f6 = (f11 * f3) / f;
                    d2 = d12;
                }
                float f16 = (f5 == 0.0f || d2 != dCeil - 1.0d) ? f15 : f5;
                float f17 = f3;
                float f18 = f2;
                double d13 = f16;
                float fCos2 = (float) (Math.cos(d11) * d13);
                float fSin3 = (float) (Math.sin(d11) * d13);
                if (fFloatValue4 == 0.0f && f18 == 0.0f) {
                    this.path.lineTo(fCos2, fSin3);
                    f9 = fCos2;
                    f8 = fSin3;
                    d3 = dCeil;
                    f7 = f11;
                } else {
                    d3 = dCeil;
                    f7 = f11;
                    double dAtan2 = (float) (Math.atan2(fSin, f14) - 1.5707963267948966d);
                    float fCos3 = (float) Math.cos(dAtan2);
                    float fSin4 = (float) Math.sin(dAtan2);
                    float f19 = fSin;
                    f8 = fSin3;
                    double dAtan22 = (float) (Math.atan2(fSin3, fCos2) - 1.5707963267948966d);
                    float fCos4 = (float) Math.cos(dAtan22);
                    float fSin5 = (float) Math.sin(dAtan22);
                    float f20 = z2 ? fFloatValue4 : f18;
                    float f21 = z2 ? f18 : fFloatValue4;
                    float f22 = (z2 ? fFloatValue3 : f4) * f20 * 0.47829f;
                    float f23 = fCos3 * f22;
                    float f24 = f22 * fSin4;
                    float f25 = (z2 ? f4 : fFloatValue3) * f21 * 0.47829f;
                    float f26 = fCos4 * f25;
                    float f27 = f25 * fSin5;
                    if (f13 != 0.0f) {
                        if (i == 0) {
                            f23 *= f17;
                            f24 *= f17;
                        } else if (d2 == d3 - 1.0d) {
                            f26 *= f17;
                            f27 *= f17;
                        }
                    }
                    f9 = fCos2;
                    this.path.cubicTo(f14 - f23, f19 - f24, fCos2 + f26, f8 + f27, f9, f8);
                }
                d11 += f6;
                z2 = !z2;
                i++;
                f2 = f18;
                f3 = f17;
                dCeil = d3;
                f11 = f7;
                f14 = f9;
                fSin = f8;
            }
            PointF pointF = (PointF) baseKeyframeAnimation.getValue();
            this.path.offset(pointF.x, pointF.y);
            this.path.close();
        } else if (iOrdinal == 1) {
            int iFloor = (int) Math.floor(((Float) floatKeyframeAnimation4.getValue()).floatValue());
            if (floatKeyframeAnimation3 == null) {
                f10 = 0.0f;
            } else {
                f10 = 0.0f;
                dFloatValue = ((Float) floatKeyframeAnimation3.getValue()).floatValue();
            }
            double radians2 = Math.toRadians(dFloatValue - 90.0d);
            double d14 = iFloor;
            float fFloatValue6 = ((Float) floatKeyframeAnimation2.getValue()).floatValue() / 100.0f;
            float fFloatValue7 = ((Float) floatKeyframeAnimation.getValue()).floatValue();
            double d15 = fFloatValue7;
            float fCos5 = (float) (Math.cos(radians2) * d15);
            float fSin6 = (float) (Math.sin(radians2) * d15);
            this.path.moveTo(fCos5, fSin6);
            float f28 = f10;
            double d16 = (float) (6.283185307179586d / d14);
            double d17 = radians2 + d16;
            double dCeil2 = Math.ceil(d14);
            float f29 = fCos5;
            int i2 = 0;
            while (i2 < dCeil2) {
                float fCos6 = (float) (Math.cos(d17) * d15);
                float f30 = fFloatValue6;
                float fSin7 = (float) (Math.sin(d17) * d15);
                if (f30 != f28) {
                    d4 = dCeil2;
                    d5 = d16;
                    double dAtan23 = (float) (Math.atan2(fSin6, f29) - 1.5707963267948966d);
                    float fCos7 = (float) Math.cos(dAtan23);
                    float fSin8 = (float) Math.sin(dAtan23);
                    double dAtan24 = (float) (Math.atan2(fSin7, fCos6) - 1.5707963267948966d);
                    float f31 = fFloatValue7 * f30 * 0.25f;
                    this.path.cubicTo(f29 - (fCos7 * f31), fSin6 - (fSin8 * f31), fCos6 + (((float) Math.cos(dAtan24)) * f31), fSin7 + (f31 * ((float) Math.sin(dAtan24))), fCos6, fSin7);
                    f29 = fCos6;
                    fSin6 = fSin7;
                } else {
                    f29 = fCos6;
                    fSin6 = fSin7;
                    d4 = dCeil2;
                    d5 = d16;
                    this.path.lineTo(f29, fSin6);
                }
                d17 += d5;
                i2++;
                fFloatValue6 = f30;
                dCeil2 = d4;
                d16 = d5;
            }
            PointF pointF2 = (PointF) baseKeyframeAnimation.getValue();
            this.path.offset(pointF2.x, pointF2.y);
            this.path.close();
        }
        this.path.close();
        this.trimPaths.apply(this.path);
        this.isPathValid = true;
        return this.path;
    }

    @Override // com.oplus.anim.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public final void onValueChanged() {
        this.isPathValid = false;
        this.effectiveDrawable.invalidateSelf();
    }

    @Override // com.oplus.anim.model.KeyPathElement
    public final void resolveKeyPath(KeyPath keyPath, int i, List list, KeyPath keyPath2) {
        MiscUtils.resolveKeyPath(keyPath, i, list, keyPath2, this);
    }

    @Override // com.oplus.anim.animation.content.Content
    public final void setContents(List list, List list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return;
            }
            Content content = (Content) arrayList.get(i);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.getType() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.trimPaths.contents.add(trimPathContent);
                    trimPathContent.addListener(this);
                }
            }
            i++;
        }
    }
}
