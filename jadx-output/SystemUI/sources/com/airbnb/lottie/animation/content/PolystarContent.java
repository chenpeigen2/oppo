package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PolystarContent implements PathContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {
    public boolean hidden;
    public FloatKeyframeAnimation innerRadiusAnimation;
    public FloatKeyframeAnimation innerRoundednessAnimation;
    public boolean isPathValid;
    public boolean isReversed;
    public Path lastSegmentPath;
    public PathMeasure lastSegmentPathMeasure;
    public float[] lastSegmentPosition;
    public LottieDrawable lottieDrawable;
    public String name;
    public FloatKeyframeAnimation outerRadiusAnimation;
    public FloatKeyframeAnimation outerRoundednessAnimation;
    public Path path;
    public FloatKeyframeAnimation pointsAnimation;
    public BaseKeyframeAnimation positionAnimation;
    public FloatKeyframeAnimation rotationAnimation;
    public CompoundTrimPathContent trimPaths;
    public PolystarShape.Type type;

    @Override // com.airbnb.lottie.model.KeyPathElement
    public final void addValueCallback(LottieValueCallback lottieValueCallback, Object obj) {
        FloatKeyframeAnimation floatKeyframeAnimation;
        FloatKeyframeAnimation floatKeyframeAnimation2;
        if (obj == LottieProperty.POLYSTAR_POINTS) {
            this.pointsAnimation.setValueCallback(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.POLYSTAR_ROTATION) {
            this.rotationAnimation.setValueCallback(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.POSITION) {
            this.positionAnimation.setValueCallback(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.POLYSTAR_INNER_RADIUS && (floatKeyframeAnimation2 = this.innerRadiusAnimation) != null) {
            floatKeyframeAnimation2.setValueCallback(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.POLYSTAR_OUTER_RADIUS) {
            this.outerRadiusAnimation.setValueCallback(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.POLYSTAR_INNER_ROUNDEDNESS && (floatKeyframeAnimation = this.innerRoundednessAnimation) != null) {
            floatKeyframeAnimation.setValueCallback(lottieValueCallback);
        } else if (obj == LottieProperty.POLYSTAR_OUTER_ROUNDEDNESS) {
            this.outerRoundednessAnimation.setValueCallback(lottieValueCallback);
        }
    }

    @Override // com.airbnb.lottie.animation.content.PathContent, com.airbnb.lottie.animation.content.Content, com.airbnb.lottie.animation.content.DrawingContent
    public String getName() {
        return this.name;
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    public Path getPath() {
        boolean z;
        float f;
        float f2;
        float fCos;
        float fSin;
        float f3;
        float f4;
        double d;
        float fM;
        double d2;
        float f5;
        float f6;
        double d3;
        float f7;
        float f8;
        int i;
        float f9;
        float f10;
        double d4;
        BaseKeyframeAnimation baseKeyframeAnimation;
        double d5;
        double d6;
        float f11;
        BaseKeyframeAnimation baseKeyframeAnimation2 = this.positionAnimation;
        FloatKeyframeAnimation floatKeyframeAnimation = this.outerRadiusAnimation;
        FloatKeyframeAnimation floatKeyframeAnimation2 = this.outerRoundednessAnimation;
        FloatKeyframeAnimation floatKeyframeAnimation3 = this.rotationAnimation;
        FloatKeyframeAnimation floatKeyframeAnimation4 = this.pointsAnimation;
        boolean z2 = this.isPathValid;
        Path path = this.path;
        if (z2) {
            return path;
        }
        path.reset();
        if (this.hidden) {
            this.isPathValid = true;
            return this.path;
        }
        int iOrdinal = this.type.ordinal();
        if (iOrdinal == 0) {
            z = true;
            float fFloatValue = ((Float) floatKeyframeAnimation4.getValue()).floatValue();
            double radians = Math.toRadians((floatKeyframeAnimation3 != null ? ((Float) floatKeyframeAnimation3.getValue()).floatValue() : 0.0d) - 90.0d);
            double d7 = fFloatValue;
            float f12 = (float) (6.283185307179586d / d7);
            if (this.isReversed) {
                f12 *= -1.0f;
            }
            float f13 = f12 / 2.0f;
            float f14 = fFloatValue - ((int) fFloatValue);
            if (f14 != 0.0f) {
                radians += (1.0f - f14) * f13;
            }
            float fFloatValue2 = ((Float) floatKeyframeAnimation.getValue()).floatValue();
            float fFloatValue3 = ((Float) this.innerRadiusAnimation.getValue()).floatValue();
            FloatKeyframeAnimation floatKeyframeAnimation5 = this.innerRoundednessAnimation;
            float fFloatValue4 = floatKeyframeAnimation5 != null ? ((Float) floatKeyframeAnimation5.getValue()).floatValue() / 100.0f : 0.0f;
            float fFloatValue5 = floatKeyframeAnimation2 != null ? ((Float) floatKeyframeAnimation2.getValue()).floatValue() / 100.0f : 0.0f;
            if (f14 != 0.0f) {
                fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(fFloatValue2, fFloatValue3, f14, fFloatValue3);
                f = 2.0f;
                double d8 = fM;
                double d9 = radians;
                f2 = fFloatValue5;
                float fCos2 = (float) (Math.cos(radians) * d8);
                fSin = (float) (d8 * Math.sin(d9));
                this.path.moveTo(fCos2, fSin);
                f3 = f14;
                f4 = fFloatValue2;
                fCos = fCos2;
                d = d9 + ((f12 * f14) / 2.0f);
            } else {
                double d10 = radians;
                f = 2.0f;
                f2 = fFloatValue5;
                double d11 = fFloatValue2;
                fCos = (float) (Math.cos(d10) * d11);
                fSin = (float) (d11 * Math.sin(d10));
                this.path.moveTo(fCos, fSin);
                f3 = f14;
                f4 = fFloatValue2;
                d = d10 + f13;
                fM = 0.0f;
            }
            double dCeil = Math.ceil(d7) * 2.0d;
            double d12 = d;
            float f15 = f3;
            float f16 = fCos;
            int i2 = 0;
            boolean z3 = false;
            while (true) {
                double d13 = i2;
                if (d13 >= dCeil) {
                    break;
                }
                float f17 = z3 ? f4 : fFloatValue3;
                if (fM == 0.0f || d13 != dCeil - 2.0d) {
                    d2 = d13;
                    f5 = f13;
                } else {
                    f5 = (f12 * f15) / f;
                    d2 = d13;
                }
                if (fM == 0.0f || d2 != dCeil - 1.0d) {
                    f6 = f17;
                    d3 = dCeil;
                    f7 = f2;
                } else {
                    f6 = fM;
                    f7 = f2;
                    d3 = dCeil;
                }
                double d14 = f6;
                float fCos3 = (float) (Math.cos(d12) * d14);
                float fSin2 = (float) (Math.sin(d12) * d14);
                if (fFloatValue4 == 0.0f && f7 == 0.0f) {
                    this.path.lineTo(fCos3, fSin2);
                    f10 = fCos3;
                    f9 = fSin2;
                    f8 = f12;
                    i = i2;
                } else {
                    f8 = f12;
                    i = i2;
                    double dAtan2 = (float) (Math.atan2(fSin, f16) - 1.5707963267948966d);
                    float fCos4 = (float) Math.cos(dAtan2);
                    float fSin3 = (float) Math.sin(dAtan2);
                    float f18 = fSin;
                    f9 = fSin2;
                    double dAtan22 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                    float fCos5 = (float) Math.cos(dAtan22);
                    float fSin4 = (float) Math.sin(dAtan22);
                    float f19 = z3 ? fFloatValue4 : f7;
                    float f20 = z3 ? f7 : fFloatValue4;
                    float f21 = (z3 ? fFloatValue3 : f4) * f19 * 0.47829f;
                    float f22 = fCos4 * f21;
                    float f23 = f21 * fSin3;
                    float f24 = (z3 ? f4 : fFloatValue3) * f20 * 0.47829f;
                    float f25 = fCos5 * f24;
                    float f26 = f24 * fSin4;
                    if (f14 != 0.0f) {
                        if (i == 0) {
                            f22 *= f15;
                            f23 *= f15;
                        } else if (d2 == d3 - 1.0d) {
                            f25 *= f15;
                            f26 *= f15;
                        }
                    }
                    f10 = fCos3;
                    this.path.cubicTo(f16 - f22, f18 - f23, fCos3 + f25, f9 + f26, f10, f9);
                }
                d12 += f5;
                z3 = !z3;
                i2 = i + 1;
                f2 = f7;
                f12 = f8;
                dCeil = d3;
                f16 = f10;
                fSin = f9;
            }
            PointF pointF = (PointF) baseKeyframeAnimation2.getValue();
            this.path.offset(pointF.x, pointF.y);
            this.path.close();
        } else if (iOrdinal != 1) {
            z = true;
        } else {
            float[] fArr = this.lastSegmentPosition;
            int iFloor = (int) Math.floor(((Float) floatKeyframeAnimation4.getValue()).floatValue());
            double radians2 = Math.toRadians((floatKeyframeAnimation3 != null ? ((Float) floatKeyframeAnimation3.getValue()).floatValue() : 0.0d) - 90.0d);
            double d15 = iFloor;
            float fFloatValue6 = ((Float) floatKeyframeAnimation2.getValue()).floatValue() / 100.0f;
            float fFloatValue7 = ((Float) floatKeyframeAnimation.getValue()).floatValue();
            double d16 = fFloatValue7;
            float fCos6 = (float) (Math.cos(radians2) * d16);
            z = true;
            float fSin5 = (float) (Math.sin(radians2) * d16);
            this.path.moveTo(fCos6, fSin5);
            BaseKeyframeAnimation baseKeyframeAnimation3 = baseKeyframeAnimation2;
            double d17 = (float) (6.283185307179586d / d15);
            double d18 = radians2 + d17;
            double dCeil2 = Math.ceil(d15);
            int i3 = 0;
            while (true) {
                double d19 = i3;
                if (d19 >= dCeil2) {
                    break;
                }
                float fCos7 = (float) (Math.cos(d18) * d16);
                float f27 = fFloatValue6;
                float fSin6 = (float) (Math.sin(d18) * d16);
                if (f27 != 0.0f) {
                    d4 = dCeil2;
                    baseKeyframeAnimation = baseKeyframeAnimation3;
                    d5 = d18;
                    double dAtan23 = (float) (Math.atan2(fSin5, fCos6) - 1.5707963267948966d);
                    float fCos8 = (float) Math.cos(dAtan23);
                    float fSin7 = (float) Math.sin(dAtan23);
                    double dAtan24 = (float) (Math.atan2(fSin6, fCos7) - 1.5707963267948966d);
                    float f28 = fFloatValue7 * f27 * 0.25f;
                    float f29 = fCos8 * f28;
                    float f30 = fSin7 * f28;
                    float fCos9 = ((float) Math.cos(dAtan24)) * f28;
                    float fSin8 = f28 * ((float) Math.sin(dAtan24));
                    if (d19 == d4 - 1.0d) {
                        this.lastSegmentPath.reset();
                        this.lastSegmentPath.moveTo(fCos6, fSin5);
                        float f31 = fCos6 - f29;
                        float f32 = fSin5 - f30;
                        float f33 = fCos7 + fCos9;
                        float f34 = fSin6 + fSin8;
                        f11 = fCos7;
                        this.lastSegmentPath.cubicTo(f31, f32, f33, f34, f11, fSin6);
                        this.lastSegmentPathMeasure.setPath(this.lastSegmentPath, false);
                        PathMeasure pathMeasure = this.lastSegmentPathMeasure;
                        pathMeasure.getPosTan(pathMeasure.getLength() * 0.9999f, fArr, null);
                        this.path.cubicTo(f31, f32, f33, f34, fArr[0], fArr[1]);
                    } else {
                        f11 = fCos7;
                        this.path.cubicTo(fCos6 - f29, fSin5 - f30, f11 + fCos9, fSin6 + fSin8, f11, fSin6);
                    }
                    fCos6 = f11;
                    fSin5 = fSin6;
                } else {
                    fCos6 = fCos7;
                    fSin5 = fSin6;
                    d4 = dCeil2;
                    baseKeyframeAnimation = baseKeyframeAnimation3;
                    d5 = d18;
                    if (d19 == d4 - 1.0d) {
                        d6 = d5;
                        i3++;
                        d18 = d6;
                        fFloatValue6 = f27;
                        dCeil2 = d4;
                        baseKeyframeAnimation3 = baseKeyframeAnimation;
                    } else {
                        this.path.lineTo(fCos6, fSin5);
                    }
                }
                d6 = d5 + d17;
                i3++;
                d18 = d6;
                fFloatValue6 = f27;
                dCeil2 = d4;
                baseKeyframeAnimation3 = baseKeyframeAnimation;
            }
            PointF pointF2 = (PointF) baseKeyframeAnimation3.getValue();
            this.path.offset(pointF2.x, pointF2.y);
            this.path.close();
        }
        this.path.close();
        this.trimPaths.apply(this.path);
        this.isPathValid = z;
        return this.path;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public final void onValueChanged() {
        this.isPathValid = false;
        this.lottieDrawable.invalidateSelf();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public final void resolveKeyPath(KeyPath keyPath, int i, List list, KeyPath keyPath2) {
        MiscUtils.resolveKeyPath(keyPath, i, list, keyPath2, this);
    }

    @Override // com.airbnb.lottie.animation.content.Content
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
