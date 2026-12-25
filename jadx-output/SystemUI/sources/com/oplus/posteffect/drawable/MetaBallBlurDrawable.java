package com.oplus.posteffect.drawable;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RuntimeShader;
import android.graphics.drawable.GradientDrawable;
import android.view.SurfaceControl;
import com.oplus.posteffect.BlurDrawable;
import com.oplus.posteffect.BlurParam;
import com.oplus.posteffect.ForegroundBlurParam;
import com.oplus.posteffect.agsl.DrawableShader;
import com.oplus.posteffect.params.ClipShader;
import com.oplus.posteffect.params.ClipShaderParams;
import com.oplus.posteffect.params.CornerParams;
import com.oplus.posteffect.params.CornerType;
import com.oplus.posteffect.params.CustomClip;
import com.oplus.posteffect.params.MetaBallParams;
import com.oplus.posteffect.params.MetaBallParamsKt;
import com.oplus.posteffect.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MetaBallBlurDrawable extends BlurDrawable {
    public static final Companion Companion = new Companion();
    public static final String TAG = "MetaBallBlurDrawable";
    public final int MAX_METABALL_COUNT;
    public int blendMode;
    private MetaBallParams.BlendParams blendParams;
    public int blendRange;
    public int boundsExtension;
    public float mMainBallCornerRadius;
    private CornerType mMainBallCornerType;
    public float mMainBallCornerWeight;
    private MetaBall mainBall;
    public int mainBallIndex;
    private MetaBallParams metaBallParams;
    private final List<MetaBall> metaBalls;
    public int originalBottom;
    public int originalLeft;
    public int originalRight;
    public int originalTop;
    public final float shapeRangeFactorX;
    public final float shapeRangeFactorY;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public MetaBallBlurDrawable(SurfaceControl surfaceControl, Context context, boolean z, Function1 function1, int i, float f, float f2) {
        super(surfaceControl, context, z, function1);
        this.blendRange = i;
        this.shapeRangeFactorX = f;
        this.shapeRangeFactorY = f2;
        this.metaBallParams = new MetaBallParams();
        this.metaBalls = new ArrayList();
        this.blendParams = new MetaBallParams.BlendParams();
        this.mMainBallCornerWeight = 1.0f;
        this.mMainBallCornerType = CornerType.FULL;
        this.mainBallIndex = 1;
        this.MAX_METABALL_COUNT = 3;
        if (this.blendRange > 0) {
            if (Log.DEBUG) {
                Log.d(TAG, "init " + getDrawableId() + " blendRange:" + this.blendRange);
            }
            this.boundsExtension = this.blendRange + 50;
            this.metaBallParams.setValid(true);
            syncToShader();
        }
    }

    public static void checkAndWarnIfNot4BitAligned(ClipShaderParams clipShaderParams) {
        if (clipShaderParams.getParamsArray().length % 4 != 0) {
            Log.w(TAG, "The Shader requires 4-bit alignment of the array but now array size:" + clipShaderParams.getParamsArray().length + " of " + clipShaderParams.getShaderParamName() + " The shader will display an exception !!!");
        }
    }

    public final MetaBall addMetaBall(int i, PointF pointF, PointF pointF2, float f, float f2, float f3, float f4, float f5) {
        Object obj = null;
        if (1 > i || i > this.MAX_METABALL_COUNT) {
            Log.w(TAG, "addMetaBall " + getDrawableId() + ": Invalid index " + i + ", must be 1-" + this.MAX_METABALL_COUNT);
            return null;
        }
        if (this.metaBalls.size() >= this.MAX_METABALL_COUNT) {
            Log.w(TAG, "addMetaBall " + getDrawableId() + ": Maximum number of MetaBalls (" + this.MAX_METABALL_COUNT + ") reached");
            return null;
        }
        Iterator<T> it = this.metaBalls.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((MetaBall) next).getIndex() == i) {
                obj = next;
                break;
            }
        }
        MetaBall metaBall = (MetaBall) obj;
        if (metaBall != null) {
            metaBall.setIndex(Integer.MIN_VALUE);
            StringBuilder sb = new StringBuilder("addMetaBall ");
            sb.append(getDrawableId());
            sb.append(": Index ");
            sb.append(i);
            sb.append(" is already occupied by ");
            sb.append(metaBall.isMainBall ? "main ball" : "another ball");
            Log.w(TAG, sb.toString());
        }
        MetaBall metaBall2 = new MetaBall(i, pointF.x, pointF.y, pointF2.x, pointF2.y, f, f2, f3, f4, f5, false);
        this.metaBalls.add(metaBall2);
        List<MetaBall> list = this.metaBalls;
        if (list.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new MetaBallBlurDrawable$addMetaBall$$inlined$sortBy$1(0));
        }
        Log.i(TAG, "addMetaBall " + getDrawableId() + ": index=" + i + ", pos=[" + pointF + "], size=[" + pointF2 + "], corner = [" + f + "]]");
        syncToShader();
        invalidate();
        return metaBall2;
    }

    public final void clearMetaBalls() {
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.metaBalls, (Function1) new Function1() { // from class: com.oplus.posteffect.drawable.MetaBallBlurDrawable.clearMetaBalls.1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(MetaBall metaBall) {
                return Boolean.valueOf(!metaBall.isMainBall);
            }
        });
        syncToShader();
        invalidate();
    }

    @Override // com.oplus.posteffect.BlurDrawable
    public MetaBallBlurDrawable copy(Context context) {
        MetaBallBlurDrawable metaBallBlurDrawable = new MetaBallBlurDrawable(getSurfaceControl(), context, this.blendRange, 108);
        metaBallBlurDrawable.setPathType(getPathType());
        metaBallBlurDrawable.setSmoothCornerWeight(getSmoothCornerWeight());
        metaBallBlurDrawable.setBounds(getBounds());
        synchronized (getDataLock()) {
            BlurParam drawingParam = getDrawingParam();
            ForegroundBlurParam foregroundBlurParams = getForegroundBlurParams();
            metaBallBlurDrawable.setBlurParams(drawingParam, foregroundBlurParams != null ? foregroundBlurParams.copy(foregroundBlurParams.blendMode, foregroundBlurParams.blendColorA, foregroundBlurParams.blendColorB) : null);
            metaBallBlurDrawable.setPaintAlpha(getPaintAlpha());
            CornerParams cornerParams = new CornerParams(7);
            cornerParams.copyFrom(getDrawableShader().getCornerParams());
            metaBallBlurDrawable.setCornerParams(cornerParams);
            metaBallBlurDrawable.metaBallParams.copyFrom(this.metaBallParams);
            metaBallBlurDrawable.getDrawableShader().copyAllEffectsFrom(getDrawableShader());
        }
        if (Log.DEBUG) {
            Log.d(TAG, "[copy] " + getDrawableId() + " -> " + metaBallBlurDrawable.getDrawableId());
        }
        return metaBallBlurDrawable;
    }

    public final int getBlendColorRange() {
        return 50;
    }

    public final void invalidateParam(MetaBall metaBall) {
        if (this.metaBalls.contains(metaBall)) {
            MetaBallParams.BallParams ballParams$app_sdk_release = metaBall.toBallParams$app_sdk_release();
            int index = metaBall.getIndex();
            if (index == 1) {
                this.metaBallParams.getBallParamsList().get(0).copyFrom(ballParams$app_sdk_release);
            } else if (index == 2) {
                this.metaBallParams.getBallParamsList().get(1).copyFrom(ballParams$app_sdk_release);
            } else if (index == 3) {
                this.metaBallParams.getBallParamsList().get(2).copyFrom(ballParams$app_sdk_release);
            }
            if (this.metaBallParams.valid) {
                getDrawableShader().setMetaBallParams(this.metaBallParams);
                invalidate();
            } else if (this.blendRange <= 0) {
                Log.w(TAG, "invalidateParam " + getDrawableId() + " but metaBallParams not set valid blendRange:" + this.blendRange);
            }
        }
    }

    public final boolean isMetaBallEffective() {
        return this.metaBallParams.valid;
    }

    public final boolean removeMetaBall(MetaBall metaBall) {
        if (metaBall.isMainBall) {
            Log.w(TAG, "removeMetaBall " + getDrawableId() + ": Cannot remove main ball");
            return false;
        }
        boolean zRemove = this.metaBalls.remove(metaBall);
        if (zRemove) {
            syncToShader();
            invalidate();
        }
        return zRemove;
    }

    public final void setBlendMode(int i) {
        int i2 = i == 0 ? 0 : 1;
        this.blendMode = i2;
        this.metaBallParams.setMode(i2);
        if (this.metaBallParams.valid) {
            getDrawableShader().setMetaBallParams(this.metaBallParams);
            getDrawableShader().getMetaBallParams().setMode(this.blendMode);
            invalidate();
        } else if (this.blendRange <= 0) {
            Log.w(TAG, "setBlendMode " + getDrawableId() + " but metaBallParams not set valid blendRange:" + this.blendRange);
        }
    }

    @Deprecated
    public final void setBlendParams(Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Float f7, Float f8, Float f9, Float f10) {
        Log.w(TAG, "setBlendParams " + getDrawableId() + " is deprecated: blend params are now constants in shader");
        if (f != null) {
            this.blendParams.setAntiAliasing(f.floatValue());
        }
        if (f2 != null) {
            this.blendParams.setShapeChangeRangeX(f2.floatValue());
        }
        if (f3 != null) {
            this.blendParams.setShapeChangeRangeY(f3.floatValue());
        }
        if (f4 != null) {
            this.blendParams.setShapeDis(f4.floatValue());
        }
        if (f5 != null) {
            this.blendParams.setEdgeFade(f5.floatValue());
        }
        if (f6 != null) {
            this.blendParams.setStrengthSmooth(f6.floatValue());
        }
        if (f7 != null) {
            this.blendParams.setBlendStrength(f7.floatValue());
        }
        if (f8 != null) {
            this.blendParams.setColorSpeedPixel(f8.floatValue());
        }
        if (f9 != null) {
            this.blendParams.setColorRange(f9.floatValue());
        }
        if (f10 != null) {
            this.blendParams.setColorFade(f10.floatValue());
        }
    }

    public final void setBlendRange(int i) {
        int i2 = this.blendRange;
        if (i > 0) {
            if (i2 == i) {
                return;
            }
            this.boundsExtension = i + 50;
            if (Log.DEBUG) {
                Log.d(TAG, "setBlendRange: drawable=" + getDrawableId() + " range=" + i + ", (old=" + this.blendRange + ')');
            }
            this.blendRange = i;
            this.metaBallParams.setValid(true);
            int i3 = this.originalLeft;
            if (i3 != 0 || this.originalTop != 0 || this.originalRight != 0 || this.originalBottom != 0) {
                setBounds(i3, this.originalTop, this.originalRight, this.originalBottom);
            }
            MetaBall metaBall = this.mainBall;
            if (metaBall != null) {
                metaBall.setBlendShape(this.blendRange);
            }
            syncToShader();
            invalidate();
            return;
        }
        if (i2 > 0 || this.boundsExtension != 0 || this.metaBallParams.getValid()) {
            if (Log.DEBUG) {
                Log.d(TAG, "resetBlendRange: drawable=" + getDrawableId() + " reset (range=" + i + "), old=" + this.blendRange);
            }
            this.blendRange = 0;
            this.boundsExtension = 0;
            this.metaBallParams.setValid(false);
            int i4 = this.originalLeft;
            if (i4 != 0 || this.originalTop != 0 || this.originalRight != 0 || this.originalBottom != 0) {
                setBounds(i4, this.originalTop, this.originalRight, this.originalBottom);
            }
            MetaBall metaBall2 = this.mainBall;
            if (metaBall2 != null) {
                metaBall2.setBlendShape(0.0f);
            }
            getDrawableShader().setMetaBallParams(this.metaBallParams);
            invalidate();
        }
    }

    @Override // com.oplus.posteffect.drawable.BaseDrawable, android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        Rect rect = new Rect(getBounds());
        this.originalLeft = i;
        this.originalTop = i2;
        this.originalRight = i3;
        this.originalBottom = i4;
        int i5 = this.blendMode;
        if (i5 == 0) {
            int i6 = this.boundsExtension;
            super.setBounds(i - i6, i2, i3 + i6, i4);
        } else if (i5 == 1) {
            int i7 = this.boundsExtension;
            super.setBounds(i, i2 - i7, i3, i4 + i7);
        }
        if (getBounds().equals(rect)) {
            return;
        }
        float fWidth = getBounds().width();
        float fHeight = getBounds().height();
        MetaBall metaBall = this.mainBall;
        if (metaBall == null) {
            int i8 = this.blendMode;
            if (i8 == 0) {
                fWidth -= this.boundsExtension * 2;
            } else if (i8 == 1) {
                fHeight -= this.boundsExtension * 2;
            }
            MetaBall metaBall2 = new MetaBall(this.mainBallIndex, 0.0f, 0.0f, fWidth, fHeight, this.mMainBallCornerRadius, this.mMainBallCornerWeight, this.blendRange, this.shapeRangeFactorX, this.shapeRangeFactorY, true);
            this.mainBall = metaBall2;
            this.metaBalls.add(metaBall2);
            this.metaBallParams.setIndex(this.mainBallIndex);
        } else {
            metaBall.setPosX(0.0f);
            metaBall.setPosY(0.0f);
            int i9 = this.blendMode;
            if (i9 == 0) {
                metaBall.setWidth(fWidth - (this.boundsExtension * 2));
                metaBall.setHeight(fHeight);
            } else if (i9 != 1) {
                metaBall.setWidth(fWidth);
                metaBall.setHeight(fHeight);
            } else {
                metaBall.setWidth(fWidth);
                metaBall.setHeight(fHeight - (this.boundsExtension * 2));
            }
        }
        syncToShader();
    }

    @Override // com.oplus.posteffect.drawable.BaseDrawable
    public boolean setCornerParams(CornerParams cornerParams) {
        if (!super.setCornerParams(cornerParams)) {
            return false;
        }
        this.mMainBallCornerRadius = cornerParams.getRadius();
        this.mMainBallCornerWeight = cornerParams.getWeight();
        this.mMainBallCornerType = cornerParams.getType();
        MetaBall metaBall = this.mainBall;
        if (metaBall != null) {
            metaBall.setCorner(this.mMainBallCornerRadius);
            metaBall.setWeight(this.mMainBallCornerWeight);
        }
        Iterator<T> it = this.metaBalls.iterator();
        while (it.hasNext()) {
            invalidateParam((MetaBall) it.next());
        }
        return true;
    }

    public final void setCustomClipShader(ClipShader clipShader, ClipShaderParams clipShaderParams) {
        checkAndWarnIfNot4BitAligned(clipShaderParams);
        DrawableShader drawableShader = getDrawableShader();
        CustomClip customClip = new CustomClip(clipShader, clipShaderParams);
        DrawableShader.Companion companion = DrawableShader.Companion;
        if (drawableShader.setCustomClip(customClip, false)) {
            invalidate();
        }
    }

    public final void setCustomClipShaderParams(ClipShaderParams clipShaderParams) {
        checkAndWarnIfNot4BitAligned(clipShaderParams);
        if (getDrawableShader().setCustomClipParams(clipShaderParams)) {
            invalidate();
        }
    }

    public final void setGradientColors(GradientDrawable.Orientation orientation, int[] iArr) {
        if (iArr.length == 0 || iArr.length > 4) {
            Log.w(TAG, "setGradientColors " + getDrawableId() + ": max support color 4 but set " + iArr.length);
            return;
        }
        int iOrdinal = orientation.ordinal();
        int length = iArr.length;
        Integer orNull = ArraysKt___ArraysKt.getOrNull(iArr, 0);
        int iIntValue = orNull != null ? orNull.intValue() : 0;
        Integer orNull2 = ArraysKt___ArraysKt.getOrNull(iArr, 1);
        int iIntValue2 = orNull2 != null ? orNull2.intValue() : 0;
        Integer orNull3 = ArraysKt___ArraysKt.getOrNull(iArr, 2);
        int iIntValue3 = orNull3 != null ? orNull3.intValue() : 0;
        Integer orNull4 = ArraysKt___ArraysKt.getOrNull(iArr, 3);
        MetaBallParams.GradientColor gradientColor = new MetaBallParams.GradientColor(iOrdinal, length, iIntValue, iIntValue2, iIntValue3, orNull4 != null ? orNull4.intValue() : 0);
        this.metaBallParams.getGradientColor().copyFrom(gradientColor);
        RuntimeShader shaderDirect = getDrawableShader().getShaderDirect();
        if (shaderDirect != null) {
            MetaBallParamsKt.setMetaBallGradientColorUniform(shaderDirect, gradientColor);
        }
        getDrawableShader().getMetaBallParams().setGradientColor(gradientColor);
        invalidate();
    }

    public final void setMainBallIndex(int i) {
        Object next;
        if (1 > i || i > this.MAX_METABALL_COUNT) {
            Log.w(TAG, "setMainBallIndex " + getDrawableId() + ": Invalid index " + i + ", must be 1-" + this.MAX_METABALL_COUNT);
            return;
        }
        this.mainBallIndex = i;
        MetaBall metaBall = this.mainBall;
        if (metaBall != null) {
            Iterator<T> it = this.metaBalls.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                MetaBall metaBall2 = (MetaBall) next;
                if (metaBall2.getIndex() == i && metaBall2 != metaBall) {
                    break;
                }
            }
            MetaBall metaBall3 = (MetaBall) next;
            if (metaBall3 != null) {
                Log.w(TAG, "setMainBallIndex " + getDrawableId() + ": Index " + i + " is already occupied, swapping indices");
                metaBall3.setIndex(metaBall.getIndex());
            }
            metaBall.setIndex(i);
            List<MetaBall> list = this.metaBalls;
            if (list.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new MetaBallBlurDrawable$addMetaBall$$inlined$sortBy$1(1));
            }
            syncToShader();
            invalidate();
        }
    }

    public final void setMetaColor(int i) {
        setGradientColors(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{i});
    }

    public final void syncToShader() {
        Object obj;
        Object next;
        Object next2;
        MetaBallParams metaBallParams = this.metaBallParams;
        if (!metaBallParams.valid) {
            Log.w(TAG, "syncToShader " + getDrawableId() + ": metaBallParams is not valid");
            return;
        }
        metaBallParams.setMode(this.blendMode);
        this.metaBallParams.setIndex(this.mainBall != null ? r1.getIndex() : 1.0f);
        Iterator<T> it = this.metaBalls.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((MetaBall) next).getIndex() == 1) {
                    break;
                }
            }
        }
        MetaBall metaBall = (MetaBall) next;
        Iterator<T> it2 = this.metaBalls.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            } else {
                next2 = it2.next();
                if (((MetaBall) next2).getIndex() == 2) {
                    break;
                }
            }
        }
        MetaBall metaBall2 = (MetaBall) next2;
        Iterator<T> it3 = this.metaBalls.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next3 = it3.next();
            if (((MetaBall) next3).getIndex() == 3) {
                obj = next3;
                break;
            }
        }
        MetaBall metaBall3 = (MetaBall) obj;
        MetaBallParams metaBallParams2 = this.metaBallParams;
        if (metaBall != null) {
            metaBallParams2.getBallParamsList().get(0).copyFrom(metaBall.toBallParams$app_sdk_release());
        } else {
            metaBallParams2.getBallParamsList().get(0).copyFrom(new MetaBallParams.BallParams());
        }
        MetaBallParams metaBallParams3 = this.metaBallParams;
        if (metaBall2 != null) {
            metaBallParams3.getBallParamsList().get(1).copyFrom(metaBall2.toBallParams$app_sdk_release());
        } else {
            metaBallParams3.getBallParamsList().get(1).copyFrom(new MetaBallParams.BallParams());
        }
        MetaBallParams metaBallParams4 = this.metaBallParams;
        if (metaBall3 != null) {
            metaBallParams4.getBallParamsList().get(2).copyFrom(metaBall3.toBallParams$app_sdk_release());
        } else {
            metaBallParams4.getBallParamsList().get(2).copyFrom(new MetaBallParams.BallParams());
        }
        this.metaBallParams.getBlendParams().copyFrom(this.blendParams);
        getDrawableShader().setMetaBallParams(this.metaBallParams);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MetaBall {
        public float blendShape;
        public float corner;
        public float height;
        public int index;
        public final boolean isMainBall;
        public float posX;
        public float posY;
        public float shapeRangeFactorX;
        public float shapeRangeFactorY;
        public float weight;
        public float width;

        public MetaBall(int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, boolean z) {
            this.index = i;
            this.posX = f;
            this.posY = f2;
            this.width = f3;
            this.height = f4;
            this.corner = f5;
            this.weight = f6;
            this.blendShape = f7;
            this.shapeRangeFactorX = f8;
            this.shapeRangeFactorY = f9;
            this.isMainBall = z;
        }

        public static void updateBlendShape$default(MetaBall metaBall, float f) {
            float f2 = metaBall.shapeRangeFactorX;
            float f3 = metaBall.shapeRangeFactorY;
            metaBall.blendShape = f;
            metaBall.shapeRangeFactorX = f2;
            metaBall.shapeRangeFactorY = f3;
            MetaBallBlurDrawable.this.invalidateParam(metaBall);
        }

        public final float getBlendShape() {
            return this.blendShape;
        }

        public final float getCorner() {
            return this.corner;
        }

        public final float getHeight() {
            return this.height;
        }

        public final int getIndex() {
            return this.index;
        }

        public final float getPosX() {
            return this.posX;
        }

        public final float getPosY() {
            return this.posY;
        }

        public final float getShapeRangeFactorX() {
            return this.shapeRangeFactorX;
        }

        public final float getShapeRangeFactorY() {
            return this.shapeRangeFactorY;
        }

        public final float getWeight() {
            return this.weight;
        }

        public final float getWidth() {
            return this.width;
        }

        public final void setBlendShape(float f) {
            this.blendShape = f;
        }

        public final void setCorner(float f) {
            this.corner = f;
        }

        public final void setHeight(float f) {
            this.height = f;
        }

        public final void setIndex(int i) {
            this.index = i;
        }

        public final void setPosX(float f) {
            this.posX = f;
        }

        public final void setPosY(float f) {
            this.posY = f;
        }

        public final void setShapeRangeFactorX(float f) {
            this.shapeRangeFactorX = f;
        }

        public final void setShapeRangeFactorY(float f) {
            this.shapeRangeFactorY = f;
        }

        public final void setWeight(float f) {
            this.weight = f;
        }

        public final void setWidth(float f) {
            this.width = f;
        }

        public final MetaBallParams.BallParams toBallParams$app_sdk_release() {
            float f = this.posX;
            float f2 = this.posY;
            float f3 = this.width;
            float f4 = this.height;
            MetaBallBlurDrawable metaBallBlurDrawable = MetaBallBlurDrawable.this;
            CornerType cornerType = metaBallBlurDrawable.mMainBallCornerType;
            float f5 = this.corner;
            CornerType cornerType2 = CornerType.CONIC;
            if (cornerType == cornerType2) {
                f5 *= 1.5f;
            }
            CornerType cornerType3 = metaBallBlurDrawable.mMainBallCornerType;
            float f6 = this.weight;
            if (cornerType3 == cornerType2) {
                f6 = (8.0f * f6) / ((f6 * 3.0f) + 3.0f);
            }
            return new MetaBallParams.BallParams(f, f2, f3, f4, f5, f6, this.blendShape, this.shapeRangeFactorX, this.shapeRangeFactorY);
        }

        public final void updatePosition(PointF pointF) {
            this.posX = pointF.x;
            this.posY = pointF.y;
            MetaBallBlurDrawable.this.invalidateParam(this);
        }

        public final void updateSize(float f, float f2) {
            this.width = f;
            this.height = f2;
            MetaBallBlurDrawable.this.invalidateParam(this);
        }

        public final void updatePosition(float f, float f2) {
            this.posX = f;
            this.posY = f2;
            MetaBallBlurDrawable.this.invalidateParam(this);
        }
    }

    public /* synthetic */ MetaBallBlurDrawable(SurfaceControl surfaceControl, Context context, int i, int i2) {
        this(surfaceControl, context, true, null, (i2 & 16) != 0 ? 0 : i, 1.2f, 2.0f);
    }
}
