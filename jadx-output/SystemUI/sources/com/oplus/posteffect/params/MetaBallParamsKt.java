package com.oplus.posteffect.params;

import android.graphics.Color;
import android.graphics.RuntimeShader;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.oplus.posteffect.agsl.BlurDrawableShaderBaseStringKt;
import com.oplus.posteffect.agsl.BlurDrawableShaderMetaBallStringKt;
import com.oplus.posteffect.params.MetaBallParams;
import com.oplus.posteffect.util.Log;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class MetaBallParamsKt {
    private static final String TAG = "MetaBallParams";

    public static final float[] buildBallArray(float[] fArr, MetaBallParams.BallParams ballParams, MetaBallParams.BallParams ballParams2, boolean z) {
        float[] fArr2 = new float[8];
        float f = fArr[0];
        float f2 = fArr[1];
        if (z && Intrinsics.areEqual(ballParams, ballParams2)) {
            ArraysKt___ArraysJvmKt.fill(fArr2, 0.0f, 0, 8);
            return fArr2;
        }
        float posX = ballParams.getPosX();
        float posY = ballParams.getPosY();
        float posX2 = ballParams2.getPosX();
        float posY2 = ballParams2.getPosY();
        fArr2[0] = (posX2 - posX) + f;
        fArr2[1] = (posY - posY2) + f2;
        fArr2[2] = ballParams2.getWidth() * 0.5f;
        float height = ballParams2.getHeight() * 0.5f;
        fArr2[3] = height;
        fArr2[3] = Math.min(1.0f, height) + height;
        fArr2[4] = Math.min(Math.min(1.0f, ballParams2.getCorner()) + ballParams2.getCorner(), Math.min(fArr2[2], fArr2[3]));
        fArr2[5] = ballParams2.getWeight();
        fArr2[6] = 0.0f;
        fArr2[7] = 0.0f;
        return fArr2;
    }

    public static final MetaBallUniformResult buildMetaBallUniformArrays(float[] fArr, MetaBallParams metaBallParams) {
        float[] fArrBuildBallArray;
        float[] fArrBuildBallArray2;
        MetaBallParams.BallParams ballParams;
        float[] fArr2;
        float[] fArrBuildBallArray3;
        MetaBallParams.BallParams currentBallParams = metaBallParams != null ? metaBallParams.getCurrentBallParams() : null;
        List<MetaBallParams.BallParams> influenceBallParams = metaBallParams != null ? metaBallParams.getInfluenceBallParams() : null;
        if (currentBallParams == null || currentBallParams.width <= 0.0f || currentBallParams.height <= 0.0f) {
            return MetaBallUniformResult.Companion.getDisabled();
        }
        int index = (int) metaBallParams.getIndex();
        if (!isValidMetaBall(metaBallParams)) {
            buildBallArray(fArr, currentBallParams, currentBallParams, false);
            return new MetaBallUniformResult();
        }
        MetaBallParams.BallParams ballParams2 = influenceBallParams != null ? influenceBallParams.get(0) : null;
        MetaBallParams.BallParams ballParams3 = influenceBallParams != null ? influenceBallParams.get(1) : null;
        if (ballParams2 == null || ballParams3 == null) {
            return new MetaBallUniformResult();
        }
        if (index != 1) {
            if (index == 2) {
                fArrBuildBallArray3 = buildBallArray(fArr, currentBallParams, ballParams2, true);
                fArrBuildBallArray = buildBallArray(fArr, currentBallParams, currentBallParams, false);
                fArrBuildBallArray2 = buildBallArray(fArr, currentBallParams, ballParams3, true);
                ballParams = ballParams3;
                ballParams3 = currentBallParams;
            } else {
                if (index != 3) {
                    return new MetaBallUniformResult();
                }
                fArrBuildBallArray3 = buildBallArray(fArr, currentBallParams, ballParams2, true);
                fArrBuildBallArray = buildBallArray(fArr, currentBallParams, ballParams3, true);
                fArrBuildBallArray2 = buildBallArray(fArr, currentBallParams, currentBallParams, false);
                ballParams = currentBallParams;
            }
            fArr2 = fArrBuildBallArray3;
            currentBallParams = ballParams2;
        } else {
            float[] fArrBuildBallArray4 = buildBallArray(fArr, currentBallParams, currentBallParams, false);
            fArrBuildBallArray = buildBallArray(fArr, currentBallParams, ballParams2, true);
            fArrBuildBallArray2 = buildBallArray(fArr, currentBallParams, ballParams3, true);
            ballParams = ballParams3;
            fArr2 = fArrBuildBallArray4;
            ballParams3 = ballParams2;
        }
        float[] fArr3 = fArrBuildBallArray;
        int size = influenceBallParams.size();
        return new MetaBallUniformResult(true, fArr2, fArr3, fArrBuildBallArray2, size > 0 ? buildPreCmpArray(currentBallParams, ballParams3, fArr2, fArr3, metaBallParams.getMode()) : new float[24], size > 1 ? buildPreCmpArray(currentBallParams, ballParams, fArr2, fArrBuildBallArray2, metaBallParams.getMode()) : new float[24], size > 1 ? buildPreCmpArray(ballParams3, ballParams, fArr3, fArrBuildBallArray2, metaBallParams.getMode()) : new float[24]);
    }

    public static final float[] buildPreCmpArray(MetaBallParams.BallParams ballParams, MetaBallParams.BallParams ballParams2, float[] fArr, float[] fArr2, float f) {
        float y;
        float f2;
        float x;
        float fSqrt;
        float fMin;
        float fMin2;
        float[] fArr3 = new float[24];
        MetaBallRect metaBallRect = new MetaBallRect(new Vec2(fArr[0], fArr[1]), new Vec2(fArr[2], fArr[3]), fArr[4]);
        MetaBallRect metaBallRect2 = new MetaBallRect(new Vec2(fArr2[0], fArr2[1]), new Vec2(fArr2[2], fArr2[3]), fArr2[4]);
        boolean z = f < 0.5f;
        Vec2 vec2Minus = metaBallRect.getCenter().minus(metaBallRect.getHalfSize());
        Vec2 vec2Minus2 = metaBallRect2.getCenter().minus(metaBallRect2.getHalfSize());
        Vec2 vec2 = new Vec2(Math.min(vec2Minus.getX(), vec2Minus2.getX()), Math.min(vec2Minus.getY(), vec2Minus2.getY()));
        Vec2 vec2Plus = metaBallRect.getCenter().plus(metaBallRect.getHalfSize());
        Vec2 vec2Plus2 = metaBallRect2.getCenter().plus(metaBallRect2.getHalfSize());
        Vec2 vec22 = new Vec2(Math.max(vec2Plus.getX(), vec2Plus2.getX()), Math.max(vec2Plus.getY(), vec2Plus2.getY()));
        MetaBallRect metaBallRect3 = new MetaBallRect(vec2.plus(vec22).times(0.5f), vec22.minus(vec2).times(0.5f), 0.0f);
        Vec2 halfSize = metaBallRect.getHalfSize();
        float x2 = z ? halfSize.getX() : halfSize.getY();
        Vec2 halfSize2 = metaBallRect2.getHalfSize();
        float x3 = z ? halfSize2.getX() : halfSize2.getY();
        Vec2 halfSize3 = metaBallRect3.getHalfSize();
        float x4 = z ? halfSize3.getX() : halfSize3.getY();
        Vec2 halfSize4 = metaBallRect.getHalfSize();
        float y2 = z ? halfSize4.getY() : halfSize4.getX();
        Vec2 halfSize5 = metaBallRect2.getHalfSize();
        float y3 = z ? halfSize5.getY() : halfSize5.getX();
        float f3 = ((x2 + x3) - x4) * 2.0f;
        float fMax = Math.max(metaBallRect.getCorner(), metaBallRect2.getCorner());
        float fMax2 = Math.max(metaBallRect2.getCorner() + metaBallRect.getCorner(), 20.0f);
        float fSmoothstep = smoothstep(fMax - fMax2, fMax, f3);
        float f4 = fMax2 * 0.5f;
        float fSmoothstep2 = smoothstep(f4, 0.0f, x4 - Math.max(x2, x3));
        float fAbs = Math.abs(y2 - y3);
        float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(fSmoothstep2, fSmoothstep, smoothstep(0.0f, f4, fAbs), fSmoothstep);
        Vec2 vec23 = new Vec2(1.0f, 0.0f);
        Vec2 vec24 = new Vec2(0.0f, 0.0f);
        float fMin3 = Math.min(x2, x3);
        Vec2 vec25 = z ? new Vec2(fMin3, 0.0f) : new Vec2(0.0f, fMin3);
        MetaBallRect metaBallRect4 = new MetaBallRect(metaBallRect.getCenter(), metaBallRect.getHalfSize().minus(vec25), 0.0f);
        MetaBallRect metaBallRect5 = new MetaBallRect(metaBallRect2.getCenter(), metaBallRect2.getHalfSize().minus(vec25), 0.0f);
        Vec2 vec2Minus3 = metaBallRect4.getCenter().minus(metaBallRect4.getHalfSize());
        Vec2 vec2Plus3 = metaBallRect4.getCenter().plus(metaBallRect4.getHalfSize());
        Vec2 vec2Minus4 = metaBallRect5.getCenter().minus(metaBallRect5.getHalfSize());
        Vec2 vec2Plus4 = metaBallRect5.getCenter().plus(metaBallRect5.getHalfSize());
        boolean z2 = vec2Plus3.getX() >= vec2Minus4.getX() && vec2Plus4.getX() >= vec2Minus3.getX();
        boolean z3 = vec2Plus3.getY() >= vec2Minus4.getY() && vec2Plus4.getY() >= vec2Minus3.getY();
        if (z2 && z3) {
            fSqrt = 0.0f;
        } else {
            vec24 = new Vec2(Math.max(vec2Minus3.getX(), vec2Minus4.getX()) + Math.min(vec2Plus3.getX(), vec2Plus4.getX()), Math.max(vec2Minus3.getY(), vec2Minus4.getY()) + Math.min(vec2Plus3.getY(), vec2Plus4.getY())).times(0.5f);
            if (z) {
                if (vec2Plus3.getX() < vec2Minus4.getX()) {
                    x = vec2Minus4.getX() - vec2Plus3.getX();
                } else if (vec2Plus4.getX() < vec2Minus3.getX()) {
                    x = -(vec2Minus3.getX() - vec2Plus4.getX());
                }
                f2 = 0.0f;
                fSqrt = (float) Math.sqrt((f2 * f2) + (x * x));
                vec23 = new Vec2(x, f2).normalize();
            } else {
                if (vec2Plus3.getY() < vec2Minus4.getY()) {
                    y = vec2Minus4.getY() - vec2Plus3.getY();
                } else if (vec2Plus4.getY() < vec2Minus3.getY()) {
                    y = -(vec2Minus3.getY() - vec2Plus4.getY());
                }
                f2 = y;
                x = 0.0f;
                fSqrt = (float) Math.sqrt((f2 * f2) + (x * x));
                vec23 = new Vec2(x, f2).normalize();
            }
            x = 0.0f;
            f2 = 0.0f;
            fSqrt = (float) Math.sqrt((f2 * f2) + (x * x));
            vec23 = new Vec2(x, f2).normalize();
        }
        Pair pair = new Pair(Float.valueOf(fAbs), new ProcessReturn(metaBallRect3, vec23, vec24, fM, fSqrt, f3));
        float fFloatValue = ((Number) pair.component1()).floatValue();
        ProcessReturn processReturn = (ProcessReturn) pair.component2();
        float fSmoothstep3 = smoothstep(5.0f, 0.0f, fFloatValue);
        float fMax3 = Math.max(-processReturn.getShortLen(), 0.0f);
        float blendShape = ballParams2.getBlendShape() + ballParams.getBlendShape();
        float fSmoothstep4 = smoothstep(5.0f + blendShape, blendShape, fMax3);
        if (f > 0.5f) {
            fMin = Math.min(metaBallRect.getHalfSize().getX(), metaBallRect2.getHalfSize().getX());
            fMin2 = Math.min(metaBallRect.getHalfSize().getY(), metaBallRect2.getHalfSize().getY());
        } else {
            fMin = Math.min(metaBallRect.getHalfSize().getY(), metaBallRect2.getHalfSize().getY());
            fMin2 = Math.min(metaBallRect.getHalfSize().getX(), metaBallRect2.getHalfSize().getX());
        }
        float fSmoothstep5 = smoothstep(fMin2, -blendShape, processReturn.getShortLen()) * fSmoothstep4;
        float fSmoothstep6 = (smoothstep(12.5f, 0.0f, Math.abs(((-fSmoothstep5) * blendShape) - processReturn.getShortLen())) * (-0.14999998f)) + 1.0f;
        float shortLen = (blendShape * fSmoothstep5) + processReturn.getShortLen();
        float fSmoothstep7 = ((shortLen > 0.0f ? 1.0f : 0.0f) * 0.2f) + (smoothstep(0.0f, 20.0f, shortLen) * 0.8f);
        float f5 = fMax3 * 0.5f;
        float fMax4 = Math.max((ballParams.getShapeRangeFactorY() * ballParams.getBlendShape()) + f5, 0.001f);
        float fMax5 = Math.max(ballParams.getShapeRangeFactorX() * fMin, 0.001f);
        float blendShape2 = ballParams.getBlendShape() * fSmoothstep5;
        float fMax6 = Math.max((ballParams2.getShapeRangeFactorY() * ballParams2.getBlendShape()) + f5, 0.001f);
        float fMax7 = Math.max(fMin * ballParams2.getShapeRangeFactorX(), 0.001f);
        float blendShape3 = ballParams2.getBlendShape() * fSmoothstep5;
        float fMin4 = Math.min(metaBallRect.getCorner(), metaBallRect2.getCorner());
        float p = processReturn.getP() * fSmoothstep3;
        float fSmoothstep8 = smoothstep(0.0f, 26.0f, shortLen);
        if (fSmoothstep8 >= 0.5f) {
            fSmoothstep8 = 1.0f - fSmoothstep8;
        }
        float fPow = ((float) Math.pow(fSmoothstep8 * 2.0f, 0.30000001192092896d)) * 0.5f;
        if (fSmoothstep8 >= 0.5f) {
            fPow = 1.0f - fPow;
        }
        fArr3[0] = processReturn.getPoint_c().getX();
        fArr3[1] = processReturn.getPoint_c().getY();
        fArr3[2] = processReturn.getDir_c().getX();
        fArr3[3] = processReturn.getDir_c().getY();
        fArr3[4] = processReturn.getRect_c().getCenter().getX();
        fArr3[5] = processReturn.getRect_c().getCenter().getY();
        fArr3[6] = processReturn.getRect_c().getHalfSize().getX();
        fArr3[7] = processReturn.getRect_c().getHalfSize().getY();
        fArr3[8] = fMin4;
        fArr3[9] = fMax4;
        fArr3[10] = fMax5;
        fArr3[11] = blendShape2;
        fArr3[12] = fMax6;
        fArr3[13] = fMax7;
        fArr3[14] = blendShape3;
        fArr3[15] = fSmoothstep6;
        fArr3[16] = p;
        fArr3[17] = fPow * 25.0f;
        fArr3[18] = shortLen;
        fArr3[19] = fSmoothstep7;
        fArr3[20] = fSmoothstep5;
        return fArr3;
    }

    public static final boolean isValidMetaBall(MetaBallParams metaBallParams) {
        Float fValueOf = metaBallParams != null ? Float.valueOf(metaBallParams.getIndex()) : null;
        fValueOf.getClass();
        if (fValueOf.floatValue() < 1.0f || metaBallParams.getIndex() > 3.0f) {
            return false;
        }
        return metaBallParams.getMode() == 0.0f || metaBallParams.getMode() == 1.0f;
    }

    public static final void setEnableMetaBall(RuntimeShader runtimeShader, boolean z) {
        runtimeShader.setIntUniform(BlurDrawableShaderBaseStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_ENABLE_META_BALL, z ? 1 : 0);
    }

    public static final void setMetaBallBall1Uniform(RuntimeShader runtimeShader, MetaBallParams.BallParams ballParams, float[] fArr) {
        try {
            runtimeShader.setFloatUniform(BlurDrawableShaderMetaBallStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_BALL1_ARRAY, buildBallArray(fArr, ballParams, ballParams, true));
        } catch (Throwable th) {
            Log.e(TAG, "setMetaBallBall1Uniform fail. e=" + th);
        }
    }

    public static final void setMetaBallBall2Uniform(RuntimeShader runtimeShader, MetaBallParams.BallParams ballParams, float[] fArr) {
        try {
            runtimeShader.setFloatUniform(BlurDrawableShaderMetaBallStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_BALL2_ARRAY, buildBallArray(fArr, ballParams, ballParams, true));
        } catch (Throwable th) {
            Log.e(TAG, "setMetaBallBall2Uniform fail. e=" + th);
        }
    }

    public static final void setMetaBallBall3Uniform(RuntimeShader runtimeShader, MetaBallParams.BallParams ballParams, float[] fArr) {
        try {
            runtimeShader.setFloatUniform(BlurDrawableShaderMetaBallStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_BALL3_ARRAY, buildBallArray(fArr, ballParams, ballParams, true));
        } catch (Throwable th) {
            Log.e(TAG, "setMetaBallBall3Uniform fail. e=" + th);
        }
    }

    public static final void setMetaBallColorUniform(RuntimeShader runtimeShader, int i) {
        Log.i(TAG, "setMetaBallColorUniform: " + i + " (now in u_colorArray)");
    }

    public static final void setMetaBallGradientColorUniform(RuntimeShader runtimeShader, MetaBallParams.GradientColor gradientColor) {
        try {
            float[] fArr = new float[20];
            fArr[0] = gradientColor.getType();
            fArr[1] = gradientColor.getNumColor();
            System.arraycopy(Color.valueOf(gradientColor.getColor1()).getComponents(), 0, fArr, 2, 4);
            System.arraycopy(Color.valueOf(gradientColor.getColor2()).getComponents(), 0, fArr, 6, 4);
            System.arraycopy(Color.valueOf(gradientColor.getColor3()).getComponents(), 0, fArr, 10, 4);
            System.arraycopy(Color.valueOf(gradientColor.getColor4()).getComponents(), 0, fArr, 14, 4);
            fArr[18] = 0.0f;
            fArr[19] = 0.0f;
            runtimeShader.setFloatUniform(BlurDrawableShaderBaseStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_COLOR, fArr);
        } catch (Throwable th) {
            Log.e(TAG, "setMetaBallGradientColorUniform fail. e=" + th);
        }
    }

    public static final void setMetaBallIndexUniform(RuntimeShader runtimeShader, float f) {
        Log.i(TAG, "setMetaBallIndexUniform: " + f + " (now in u_commonArray)");
    }

    public static final void setMetaBallModeUniform(RuntimeShader runtimeShader, float f) {
        Log.w(TAG, "setMetaBallModeUniform is deprecated, use setMetaBallCommonArrayUniform instead");
    }

    public static final void setMetaBallResolutionUniform(RuntimeShader runtimeShader, Vec2 vec2) {
        Log.w(TAG, "setMetaBallResolutionUniform is deprecated, use setMetaBallCommonArrayUniform instead");
    }

    public static final void setMetaBallSingleBallUniform(RuntimeShader runtimeShader, String str, MetaBallParams.BallParams ballParams) {
        float[] fArr = {ballParams.getPosX(), ballParams.getPosY(), ballParams.getWidth(), ballParams.getHeight(), ballParams.getCorner(), ballParams.getWeight(), ballParams.getBlendShape(), ballParams.getShapeRangeFactorY(), ballParams.getShapeRangeFactorX(), 0.0f, 0.0f, 0.0f};
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("setMetaBallSingleBallUniform [", str, "]: ");
        sbM.append(ArraysKt___ArraysKt.joinToString$default(fArr, null, 63));
        Log.i(TAG, sbM.toString());
        runtimeShader.setFloatUniform(str, fArr);
    }

    public static final void setMetaBallUniform(RuntimeShader runtimeShader, MetaBallParams metaBallParams, float[] fArr) {
        if (metaBallParams != null) {
            MetaBallParams metaBallParams2 = metaBallParams.valid ? metaBallParams : null;
            if (metaBallParams2 != null) {
                try {
                    setEnableMetaBall(runtimeShader, false);
                    runtimeShader.setIntUniform(BlurDrawableShaderMetaBallStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_BALL_INDEX, (int) metaBallParams2.getIndex());
                    MetaBallUniformResult metaBallUniformResultBuildMetaBallUniformArrays = buildMetaBallUniformArrays(fArr, metaBallParams);
                    runtimeShader.setFloatUniform(BlurDrawableShaderMetaBallStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_BALL1_ARRAY, metaBallUniformResultBuildMetaBallUniformArrays.getBall1Array());
                    runtimeShader.setFloatUniform(BlurDrawableShaderMetaBallStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_BALL2_ARRAY, metaBallUniformResultBuildMetaBallUniformArrays.getBall2Array());
                    runtimeShader.setFloatUniform(BlurDrawableShaderMetaBallStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_BALL3_ARRAY, metaBallUniformResultBuildMetaBallUniformArrays.getBall3Array());
                    runtimeShader.setFloatUniform(BlurDrawableShaderMetaBallStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_PRE_CMP_ARRAY12, metaBallUniformResultBuildMetaBallUniformArrays.getPreCmpArray12());
                    runtimeShader.setFloatUniform(BlurDrawableShaderMetaBallStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_PRE_CMP_ARRAY13, metaBallUniformResultBuildMetaBallUniformArrays.getPreCmpArray13());
                    runtimeShader.setFloatUniform(BlurDrawableShaderMetaBallStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_PRE_CMP_ARRAY23, metaBallUniformResultBuildMetaBallUniformArrays.getPreCmpArray23());
                    setMetaBallGradientColorUniform(runtimeShader, metaBallParams2.getGradientColor());
                    return;
                } catch (Throwable th) {
                    Log.e(TAG, "setMetaBallUniform fail. e=" + th);
                    return;
                }
            }
        }
        setEnableMetaBall(runtimeShader, false);
        if (metaBallParams != null) {
            setMetaBallGradientColorUniform(runtimeShader, metaBallParams.getGradientColor());
        }
    }

    public static final float smoothstep(float f, float f2, float f3) {
        if (f > f2) {
            float fCoerceIn = RangesKt___RangesKt.coerceIn((f3 - f2) / (f - f2), 0.0f, 1.0f);
            return 1.0f - ((3.0f - (fCoerceIn * 2.0f)) * (fCoerceIn * fCoerceIn));
        }
        float fCoerceIn2 = RangesKt___RangesKt.coerceIn((f3 - f) / (f2 - f), 0.0f, 1.0f);
        return (3.0f - (fCoerceIn2 * 2.0f)) * fCoerceIn2 * fCoerceIn2;
    }
}
