package com.coui.appcompat.seekbar.renderer;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.seekbar.COUIIntentSeekBar;
import com.coui.appcompat.seekbar.PlaybackState;
import com.coui.appcompat.seekbar.core.COUISeekBarCore;
import com.coui.appcompat.seekbar.core.SeekBarState;
import com.coui.appcompat.seekbar.handler.HorizontalOrientationHandler;
import com.coui.appcompat.seekbar.handler.IOrientationHandler;
import java.lang.invoke.VarHandle;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class IntentConicProgressRenderer extends StandardProgressRenderer {
    public static final Companion Companion = new Companion();
    private final COUIIntentSeekBar intentSeekBar;
    private final Matrix mBShaderMatrix;
    private LinearGradient mCachedBGradient;
    public float mGradientAlpha;
    private COUISpringAnimation mGradientAlphaAnim;
    public float mGradientAlphaFrom;
    public float mGradientAlphaTo;
    public float mLastBGradientLen;
    public boolean mLastBGradientRtl;
    public float mLastGradientLenB;
    public boolean mWasGradientVisible;
    private final Paint paintA;
    private final Paint paintB;
    private final Path pathA;
    private final Path pathB;
    private final RectF rectA;
    private final RectF rectB;
    private final RectF tempProgressRect;
    public int colorA = -493674;
    public final int colorBStart = 16777215;
    public final int colorBEnd = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$fJtcKdcG7-RkV52NCAZtsQXtm3E, reason: not valid java name */
    public static void m8929$r8$lambda$fJtcKdcG7RkV52NCAZtsQXtm3E(IntentConicProgressRenderer intentConicProgressRenderer, float f) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f / 10000.0f, 0.0f, 1.0f);
        float f2 = intentConicProgressRenderer.mGradientAlphaFrom;
        intentConicProgressRenderer.mGradientAlpha = RangesKt___RangesKt.coerceIn(DrawerArrowDrawable$$ExternalSyntheticOutline0.m(intentConicProgressRenderer.mGradientAlphaTo, f2, fCoerceIn, f2), 0.0f, 1.0f);
        intentConicProgressRenderer.intentSeekBar.invalidate();
    }

    public static void $r8$lambda$qSKqCS08MnfmCapv333VKwSjpmY(IntentConicProgressRenderer intentConicProgressRenderer, boolean z) {
        if (z) {
            return;
        }
        intentConicProgressRenderer.mGradientAlpha = intentConicProgressRenderer.mGradientAlphaTo;
        intentConicProgressRenderer.intentSeekBar.invalidate();
    }

    public IntentConicProgressRenderer(COUIIntentSeekBar cOUIIntentSeekBar) {
        this.intentSeekBar = cOUIIntentSeekBar;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(this.colorA);
        this.paintA = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        this.paintB = paint2;
        this.rectA = new RectF();
        this.rectB = new RectF();
        this.pathA = new Path();
        this.pathB = new Path();
        this.tempProgressRect = new RectF();
        this.mBShaderMatrix = new Matrix();
    }

    @Override // com.coui.appcompat.seekbar.renderer.StandardProgressRenderer, com.coui.appcompat.seekbar.renderer.IProgressRenderer
    public void drawProgress(Canvas canvas, SeekBarState seekBarState) {
        float f;
        float f2;
        float f3;
        float heightBottomDeformedDownValue;
        float heightTopDeformedUpValue;
        float heightTopDeformedUpValue2;
        if (seekBarState.getShowProgress()) {
            COUISeekBarCore view = seekBarState.getView();
            if (view == null) {
                view = null;
            }
            if (view == null) {
                return;
            }
            if (!(view instanceof COUIIntentSeekBar) || !this.intentSeekBar.isConicLightProgressStyle()) {
                super.drawProgress(canvas, seekBarState);
                return;
            }
            IOrientationHandler mOrientationHandler = view.getMOrientationHandler();
            if (mOrientationHandler == null) {
                return;
            }
            HorizontalOrientationHandler horizontalOrientationHandler = (HorizontalOrientationHandler) mOrientationHandler;
            horizontalOrientationHandler.calculateProgressRect(this.tempProgressRect, seekBarState);
            float seekBarLength = horizontalOrientationHandler.getSeekBarLength(view);
            float progressStart = horizontalOrientationHandler.getProgressStart(view);
            float centerCoordinate = horizontalOrientationHandler.getCenterCoordinate(view);
            float progressRectHeight = view.getProgressRectHeight(seekBarState) / 2.0f;
            float widthDeformedValue = progressRectHeight - (seekBarState.isSupportDeformation ? seekBarState.getWidthDeformedValue() : 0.0f);
            float f4 = centerCoordinate - widthDeformedValue;
            float f5 = centerCoordinate + widthDeformedValue;
            float fCoerceIn = RangesKt___RangesKt.coerceIn(RangesKt___RangesKt.coerceIn(seekBarState.getDrawProgressScale(), 0.0f, 1.0f), 0.0f, 1.0f);
            float f6 = seekBarLength * fCoerceIn;
            if (f6 <= 0.0f) {
                return;
            }
            boolean z = this.intentSeekBar.getPlaybackState() == PlaybackState.PLAYING;
            COUIIntentSeekBar cOUIIntentSeekBar = this.intentSeekBar;
            boolean z2 = cOUIIntentSeekBar.getState().isDragging || cOUIIntentSeekBar.getMStartDragging();
            if (z) {
                if (fCoerceIn > 0.2f) {
                    f2 = 5.0f;
                    f = seekBarLength / f2;
                }
                f = f6;
            } else if (z2) {
                if (fCoerceIn > 0.1f) {
                    f2 = 10.0f;
                    f = seekBarLength / f2;
                }
                f = f6;
            } else {
                f = 0.0f;
            }
            boolean z3 = f > 0.0f;
            if (z3 != this.mWasGradientVisible) {
                this.mWasGradientVisible = z3;
                float f7 = this.mGradientAlpha;
                float f8 = z3 ? 1.0f : 0.0f;
                if (this.mGradientAlphaAnim != null) {
                    f3 = seekBarLength;
                } else {
                    FloatValueHolder floatValueHolder = new FloatValueHolder(0.0f);
                    COUISpringForce cOUISpringForce = new COUISpringForce();
                    f3 = seekBarLength;
                    cOUISpringForce.setResponse(0.5f);
                    cOUISpringForce.setBounce(0.0f);
                    COUISpringAnimation spring = new COUISpringAnimation(floatValueHolder).setSpring(cOUISpringForce);
                    this.mGradientAlphaAnim = spring;
                    if (spring != null) {
                        IntentConicProgressRenderer$$ExternalSyntheticLambda0 intentConicProgressRenderer$$ExternalSyntheticLambda0 = new IntentConicProgressRenderer$$ExternalSyntheticLambda0();
                        intentConicProgressRenderer$$ExternalSyntheticLambda0.f$0 = this;
                        VarHandle.storeStoreFence();
                        spring.addUpdateListener(intentConicProgressRenderer$$ExternalSyntheticLambda0);
                    }
                    COUISpringAnimation cOUISpringAnimation = this.mGradientAlphaAnim;
                    if (cOUISpringAnimation != null) {
                        IntentConicProgressRenderer$$ExternalSyntheticLambda1 intentConicProgressRenderer$$ExternalSyntheticLambda1 = new IntentConicProgressRenderer$$ExternalSyntheticLambda1();
                        intentConicProgressRenderer$$ExternalSyntheticLambda1.f$0 = this;
                        VarHandle.storeStoreFence();
                        cOUISpringAnimation.addEndListener(intentConicProgressRenderer$$ExternalSyntheticLambda1);
                    }
                }
                COUISpringAnimation cOUISpringAnimation2 = this.mGradientAlphaAnim;
                if (cOUISpringAnimation2 != null) {
                    if (cOUISpringAnimation2.mRunning) {
                        cOUISpringAnimation2.cancel();
                    }
                    this.mGradientAlphaFrom = f7;
                    this.mGradientAlphaTo = f8;
                    cOUISpringAnimation2.setStartValue(0.0f);
                    cOUISpringAnimation2.animateToFinalPosition(10000.0f);
                }
            } else {
                f3 = seekBarLength;
            }
            if (f > 0.0f) {
                this.mLastGradientLenB = f;
            }
            if (f <= 0.0f) {
                f = this.mLastGradientLenB;
            }
            float heightBottomDeformedDownValue2 = seekBarState.isRtl ? (progressStart + f3) - f6 : progressStart + f6;
            float progressHeight = seekBarState.getExtendProgressRectForRoundCorner() ? seekBarState.getProgressHeight() / 2.0f : 0.0f;
            boolean z4 = seekBarState.isRtl;
            if (z4) {
                heightTopDeformedUpValue = progressStart + f3;
                heightBottomDeformedDownValue = heightBottomDeformedDownValue2;
            } else {
                heightBottomDeformedDownValue = heightBottomDeformedDownValue2 - f6;
                heightTopDeformedUpValue = heightBottomDeformedDownValue2;
            }
            if (progressHeight > 0.0f) {
                heightBottomDeformedDownValue -= progressHeight;
                heightTopDeformedUpValue += progressHeight;
            }
            if (seekBarState.isSupportDeformation) {
                if (z4) {
                    heightBottomDeformedDownValue = (heightBottomDeformedDownValue - seekBarState.getHeightTopDeformedUpValue()) + seekBarState.getHeightBottomDeformedDownValue();
                    heightTopDeformedUpValue = (heightTopDeformedUpValue - seekBarState.getHeightBottomDeformedUpValue()) + seekBarState.getHeightBottomDeformedDownValue();
                } else {
                    heightBottomDeformedDownValue = (heightBottomDeformedDownValue - seekBarState.getHeightBottomDeformedDownValue()) + seekBarState.getHeightBottomDeformedUpValue();
                    heightTopDeformedUpValue = (seekBarState.getHeightTopDeformedUpValue() + heightTopDeformedUpValue) - seekBarState.getHeightBottomDeformedDownValue();
                }
            }
            this.rectA.set(heightBottomDeformedDownValue, f4, heightTopDeformedUpValue, f5);
            this.pathA.reset();
            Path path = this.pathA;
            RectF rectF = this.rectA;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(rectF, progressRectHeight, progressRectHeight, direction);
            canvas.drawPath(this.pathA, this.paintA);
            if (f <= 0.0f || this.mGradientAlpha <= 0.0f) {
                return;
            }
            boolean z5 = seekBarState.isRtl;
            if (z5) {
                heightTopDeformedUpValue2 = f + heightBottomDeformedDownValue2;
            } else {
                float f9 = heightBottomDeformedDownValue2 - f;
                heightTopDeformedUpValue2 = heightBottomDeformedDownValue2;
                heightBottomDeformedDownValue2 = f9;
            }
            if (progressHeight > 0.0f) {
                heightBottomDeformedDownValue2 -= progressHeight;
                heightTopDeformedUpValue2 += progressHeight;
            }
            if (seekBarState.isSupportDeformation) {
                if (z5) {
                    heightBottomDeformedDownValue2 = (heightBottomDeformedDownValue2 - seekBarState.getHeightTopDeformedUpValue()) + seekBarState.getHeightBottomDeformedDownValue();
                    heightTopDeformedUpValue2 = (heightTopDeformedUpValue2 - seekBarState.getHeightBottomDeformedUpValue()) + seekBarState.getHeightBottomDeformedDownValue();
                } else {
                    heightBottomDeformedDownValue2 = (heightBottomDeformedDownValue2 - seekBarState.getHeightBottomDeformedDownValue()) + seekBarState.getHeightBottomDeformedUpValue();
                    heightTopDeformedUpValue2 = (seekBarState.getHeightTopDeformedUpValue() + heightTopDeformedUpValue2) - seekBarState.getHeightBottomDeformedDownValue();
                }
            }
            this.rectB.set(heightBottomDeformedDownValue2, f4, heightTopDeformedUpValue2, f5);
            this.pathB.reset();
            this.pathB.addRoundRect(this.rectB, progressRectHeight, progressRectHeight, direction);
            RectF rectF2 = this.rectB;
            float f10 = rectF2.right - rectF2.left;
            if (this.mCachedBGradient == null || f10 != this.mLastBGradientLen || seekBarState.isRtl != this.mLastBGradientRtl) {
                boolean z6 = seekBarState.isRtl;
                int i = this.colorBStart;
                int i2 = this.colorBEnd;
                this.mCachedBGradient = new LinearGradient(0.0f, 0.0f, f10, 0.0f, z6 ? i2 : i, z6 ? i : i2, Shader.TileMode.CLAMP);
                this.mLastBGradientLen = f10;
                this.mLastBGradientRtl = seekBarState.isRtl;
            }
            this.mBShaderMatrix.setTranslate(this.rectB.left, 0.0f);
            LinearGradient linearGradient = this.mCachedBGradient;
            linearGradient.getClass();
            linearGradient.setLocalMatrix(this.mBShaderMatrix);
            this.paintB.setShader(this.mCachedBGradient);
            this.paintB.setAlpha((int) (this.mGradientAlpha * 255.0f));
            canvas.drawPath(this.pathB, this.paintB);
            this.paintB.setShader(null);
            this.paintB.setAlpha(255);
        }
    }

    public final int getProgressColorA() {
        return this.colorA;
    }

    public final void release() {
        COUISpringAnimation cOUISpringAnimation = this.mGradientAlphaAnim;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        this.mGradientAlphaAnim = null;
        this.mCachedBGradient = null;
        this.mLastBGradientRtl = false;
    }

    public final void setProgressColorA(int i) {
        if (this.colorA == i) {
            return;
        }
        this.colorA = i;
        this.paintA.setColor(i);
    }
}
