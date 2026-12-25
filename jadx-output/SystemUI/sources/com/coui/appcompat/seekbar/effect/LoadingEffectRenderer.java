package com.coui.appcompat.seekbar.effect;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.seekbar.core.COUISeekBarCore;
import com.coui.appcompat.seekbar.core.SeekBarState;
import com.coui.appcompat.seekbar.olivelink.COUIIntentSeekBarParams;
import com.coui.appcompat.seekbar.olivelink.COUIIntentSeekBarParamsExtKt;
import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LoadingEffectRenderer implements IEffectRenderer {
    public static final Companion Companion = new Companion();
    private final View hostView;
    private final Paint mBufferingPaint;
    public float mBufferingProgress;
    private COUISpringAnimation mBufferingSpringAnim;
    private LinearGradient mCachedGradient;
    private final Path mClipPath;
    private final RectF mClipRect;
    private final int[] mGradientColors;
    private final float[] mGradientPositions;
    private final Paint mInitialPaint;
    public float mInitialProgress;
    private COUISpringAnimation mInitialSpringAnim;
    public boolean mInitialTailActive;
    public float mLastBufferingProgressAtInvalidate;
    public float mLastGradientLength;
    public float mLastInitialProgressAtInvalidate;
    public float mLastMidAlpha;
    public float mLoadingClipCacheCenterY;
    public float mLoadingClipCacheLength;
    public float mLoadingClipCacheProgressHeight;
    public float mLoadingClipCacheStart;
    public boolean mLoadingClipPathGeomCacheValid;
    private LoadingMode mMode;
    private LoadingEffectParams mParams;
    private final Matrix mShaderMatrix;
    public float mThrottleSeekBarTrackLengthPx;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LoadingMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadingMode[] $VALUES;
        public static final LoadingMode BUFFERING;
        public static final LoadingMode INITIAL;
        public static final LoadingMode NONE;

        static {
            LoadingMode loadingMode = new LoadingMode("NONE", 0);
            NONE = loadingMode;
            LoadingMode loadingMode2 = new LoadingMode("INITIAL", 1);
            INITIAL = loadingMode2;
            LoadingMode loadingMode3 = new LoadingMode("BUFFERING", 2);
            BUFFERING = loadingMode3;
            LoadingMode[] loadingModeArr = {loadingMode, loadingMode2, loadingMode3};
            $VALUES = loadingModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadingModeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static LoadingMode valueOf(String str) {
            return (LoadingMode) Enum.valueOf(LoadingMode.class, str);
        }

        public static LoadingMode[] values() {
            return (LoadingMode[]) $VALUES.clone();
        }
    }

    public static void $r8$lambda$F_9v_67Nlwpv4D0_36BOHJk2JGo(LoadingEffectRenderer loadingEffectRenderer, boolean z) {
        if (z || loadingEffectRenderer.mMode != LoadingMode.BUFFERING) {
            return;
        }
        COUISpringAnimation cOUISpringAnimation = loadingEffectRenderer.mBufferingSpringAnim;
        if (cOUISpringAnimation != null) {
        }
        COUISpringAnimation cOUISpringAnimation2 = loadingEffectRenderer.mBufferingSpringAnim;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.animateToFinalPosition(10000.0f);
        }
    }

    /* renamed from: $r8$lambda$Zp2QF5kVnoi7gJyCCK687FA-gj4, reason: not valid java name */
    public static void m8927$r8$lambda$Zp2QF5kVnoi7gJyCCK687FAgj4(LoadingEffectRenderer loadingEffectRenderer, boolean z) {
        if (loadingEffectRenderer.mInitialTailActive) {
            loadingEffectRenderer.mInitialTailActive = false;
            loadingEffectRenderer.mInitialProgress = 0.0f;
            loadingEffectRenderer.hostView.invalidate();
        } else if (!z && loadingEffectRenderer.mMode == LoadingMode.INITIAL) {
            COUISpringAnimation cOUISpringAnimation = loadingEffectRenderer.mInitialSpringAnim;
            if (cOUISpringAnimation != null) {
            }
            COUISpringAnimation cOUISpringAnimation2 = loadingEffectRenderer.mInitialSpringAnim;
            if (cOUISpringAnimation2 != null) {
                cOUISpringAnimation2.animateToFinalPosition(10000.0f);
            }
        }
    }

    public static void $r8$lambda$cNPdElIIwS7mksiI23JUx1co4IA(LoadingEffectRenderer loadingEffectRenderer, float f) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f / 10000.0f, 0.0f, 1.0f);
        loadingEffectRenderer.mInitialProgress = fCoerceIn;
        if (loadingEffectRenderer.shouldSkipLoadingInvalidate(fCoerceIn, loadingEffectRenderer.mLastInitialProgressAtInvalidate)) {
            return;
        }
        loadingEffectRenderer.mLastInitialProgressAtInvalidate = loadingEffectRenderer.mInitialProgress;
        loadingEffectRenderer.hostView.invalidate();
    }

    public static void $r8$lambda$ipa1pIQEa2Eb32tlOZLnHdHAkkM(LoadingEffectRenderer loadingEffectRenderer, float f) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f / 10000.0f, 0.0f, 1.0f);
        loadingEffectRenderer.mBufferingProgress = fCoerceIn;
        if (loadingEffectRenderer.shouldSkipLoadingInvalidate(fCoerceIn, loadingEffectRenderer.mLastBufferingProgressAtInvalidate)) {
            return;
        }
        loadingEffectRenderer.mLastBufferingProgressAtInvalidate = loadingEffectRenderer.mBufferingProgress;
        loadingEffectRenderer.hostView.invalidate();
    }

    public LoadingEffectRenderer(View view) {
        this.hostView = view;
        LoadingEffectParams loadingEffectParams = new LoadingEffectParams();
        loadingEffectParams.gradientLengthRatio = 0.6f;
        loadingEffectParams.gradientMidAlpha = 0.6f;
        this.mParams = loadingEffectParams;
        this.mMode = LoadingMode.NONE;
        this.mLastInitialProgressAtInvalidate = Float.NaN;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.mInitialPaint = paint;
        this.mLastBufferingProgressAtInvalidate = Float.NaN;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        this.mBufferingPaint = paint2;
        this.mClipRect = new RectF();
        this.mClipPath = new Path();
        this.mShaderMatrix = new Matrix();
        this.mLastMidAlpha = -1.0f;
        this.mGradientColors = new int[3];
        this.mGradientPositions = new float[]{0.0f, 0.5f, 1.0f};
    }

    public final void drawBufferingLoading(Canvas canvas, SeekBarState seekBarState) {
        COUISeekBarCore view = seekBarState.getView();
        if (view == null) {
            this.mThrottleSeekBarTrackLengthPx = 0.0f;
            return;
        }
        float seekBarLength = view.getSeekBarLength();
        this.mThrottleSeekBarTrackLengthPx = seekBarLength;
        if (seekBarLength <= 0.0f) {
            return;
        }
        float progressStart = view.getProgressStart();
        float centerY = seekBarState.getCenterY();
        float progressRectHeight = view.getProgressRectHeight(seekBarState);
        float f = progressRectHeight / 2.0f;
        float f2 = centerY - f;
        float f3 = centerY + f;
        float fCoerceIn = RangesKt___RangesKt.coerceIn(seekBarState.getDrawProgressScale(), 0.0f, 1.0f);
        boolean z = seekBarState.isRtl;
        float fM = z ? DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, fCoerceIn, seekBarLength, progressStart) : (seekBarLength * fCoerceIn) + progressStart;
        float f4 = z ? fCoerceIn * seekBarLength : (1.0f - fCoerceIn) * seekBarLength;
        float gradientLengthRatio = this.mParams.getGradientLengthRatio() * seekBarLength;
        float f5 = f4 + gradientLengthRatio;
        float fCoerceIn2 = RangesKt___RangesKt.coerceIn(this.mBufferingProgress, 0.0f, 1.0f);
        float f6 = seekBarState.isRtl ? fM - (f5 * fCoerceIn2) : fM + (f5 * fCoerceIn2);
        float f7 = f6 - gradientLengthRatio;
        float f8 = f6;
        ensureLoadingProgressClipPath(progressStart, seekBarLength, progressRectHeight, centerY, f2, f3, f);
        canvas.save();
        canvas.clipPath(this.mClipPath);
        LinearGradient linearGradientEnsureGradient = ensureGradient(gradientLengthRatio, this.mParams.getGradientMidAlpha());
        this.mShaderMatrix.setTranslate(f7, 0.0f);
        linearGradientEnsureGradient.setLocalMatrix(this.mShaderMatrix);
        this.mBufferingPaint.setShader(linearGradientEnsureGradient);
        canvas.drawRoundRect(f7, f2, f8, f3, f, f, this.mBufferingPaint);
        this.mBufferingPaint.setShader(null);
        canvas.restore();
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public void drawEffect(Canvas canvas, SeekBarState seekBarState, float f) {
        int iOrdinal = this.mMode.ordinal();
        if (iOrdinal == 1) {
            drawInitialLoading(canvas, seekBarState);
        } else {
            if (iOrdinal != 2) {
                return;
            }
            drawBufferingLoading(canvas, seekBarState);
        }
    }

    public final void drawInitialLoading(Canvas canvas, SeekBarState seekBarState) {
        float f;
        float f2;
        COUISeekBarCore view = seekBarState.getView();
        if (view == null) {
            this.mThrottleSeekBarTrackLengthPx = 0.0f;
            return;
        }
        float seekBarLength = view.getSeekBarLength();
        this.mThrottleSeekBarTrackLengthPx = seekBarLength;
        if (seekBarLength <= 0.0f) {
            return;
        }
        float progressStart = view.getProgressStart();
        float centerY = seekBarState.getCenterY();
        float progressRectHeight = view.getProgressRectHeight(seekBarState);
        float f3 = progressRectHeight / 2.0f;
        float f4 = centerY - f3;
        float f5 = centerY + f3;
        float gradientLengthRatio = this.mParams.getGradientLengthRatio() * seekBarLength;
        float f6 = seekBarLength + gradientLengthRatio;
        float fCoerceIn = RangesKt___RangesKt.coerceIn(this.mInitialProgress, 0.0f, 1.0f);
        float f7 = progressStart + seekBarLength;
        if (seekBarState.isRtl) {
            f2 = (f7 + gradientLengthRatio) - (f6 * fCoerceIn);
            f = f2 - gradientLengthRatio;
        } else {
            f = (progressStart - gradientLengthRatio) + (f6 * fCoerceIn);
            f2 = f + gradientLengthRatio;
        }
        float f8 = f2;
        float f9 = f;
        ensureLoadingProgressClipPath(progressStart, seekBarLength, progressRectHeight, centerY, f4, f5, f3);
        canvas.save();
        canvas.clipPath(this.mClipPath);
        LinearGradient linearGradientEnsureGradient = ensureGradient(gradientLengthRatio, this.mParams.getGradientMidAlpha());
        this.mShaderMatrix.setTranslate(f9, 0.0f);
        linearGradientEnsureGradient.setLocalMatrix(this.mShaderMatrix);
        this.mInitialPaint.setShader(linearGradientEnsureGradient);
        canvas.drawRoundRect(f9, f4, f8, f5, f3, f3, this.mInitialPaint);
        this.mInitialPaint.setShader(null);
        canvas.restore();
    }

    public final LinearGradient ensureGradient(float f, float f2) {
        if (this.mCachedGradient == null || f != this.mLastGradientLength || f2 != this.mLastMidAlpha) {
            this.mGradientColors[0] = Color.argb(0, 255, 255, 255);
            this.mGradientColors[1] = Color.argb((int) (255.0f * f2), 255, 255, 255);
            this.mGradientColors[2] = Color.argb(0, 255, 255, 255);
            this.mCachedGradient = new LinearGradient(0.0f, 0.0f, f, 0.0f, this.mGradientColors, this.mGradientPositions, Shader.TileMode.CLAMP);
            this.mLastGradientLength = f;
            this.mLastMidAlpha = f2;
        }
        LinearGradient linearGradient = this.mCachedGradient;
        linearGradient.getClass();
        return linearGradient;
    }

    public final void ensureInitialSpringAnimCreated() {
        if (this.mInitialSpringAnim != null) {
            return;
        }
        FloatValueHolder floatValueHolder = new FloatValueHolder(0.0f);
        COUISpringForce cOUISpringForce = new COUISpringForce();
        COUIIntentSeekBarParams cOUIIntentSeekBarParams = COUIIntentSeekBarParamsExtKt.get(COUIIntentSeekBarParams.Companion);
        cOUISpringForce.setResponse(cOUIIntentSeekBarParams.getInitialLoadingSpring().getResponse());
        cOUISpringForce.setBounce(cOUIIntentSeekBarParams.getInitialLoadingSpring().getBounce());
        COUISpringAnimation spring = new COUISpringAnimation(floatValueHolder).setSpring(cOUISpringForce);
        this.mInitialSpringAnim = spring;
        int i = 1;
        if (spring != null) {
            LoadingEffectRenderer$$ExternalSyntheticLambda0 loadingEffectRenderer$$ExternalSyntheticLambda0 = new LoadingEffectRenderer$$ExternalSyntheticLambda0(i);
            loadingEffectRenderer$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            spring.addUpdateListener(loadingEffectRenderer$$ExternalSyntheticLambda0);
        }
        COUISpringAnimation cOUISpringAnimation = this.mInitialSpringAnim;
        if (cOUISpringAnimation != null) {
            LoadingEffectRenderer$$ExternalSyntheticLambda1 loadingEffectRenderer$$ExternalSyntheticLambda1 = new LoadingEffectRenderer$$ExternalSyntheticLambda1(i);
            loadingEffectRenderer$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation.addEndListener(loadingEffectRenderer$$ExternalSyntheticLambda1);
        }
    }

    public final void ensureLoadingProgressClipPath(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        if (this.mLoadingClipPathGeomCacheValid && f == this.mLoadingClipCacheStart && f2 == this.mLoadingClipCacheLength && f3 == this.mLoadingClipCacheProgressHeight && f4 == this.mLoadingClipCacheCenterY) {
            return;
        }
        this.mClipRect.set(f, f5, f + f2, f6);
        this.mClipPath.reset();
        this.mClipPath.addRoundRect(this.mClipRect, f7, f7, Path.Direction.CW);
        this.mLoadingClipCacheStart = f;
        this.mLoadingClipCacheLength = f2;
        this.mLoadingClipCacheProgressHeight = f3;
        this.mLoadingClipCacheCenterY = f4;
        this.mLoadingClipPathGeomCacheValid = true;
    }

    public final LoadingMode getCurrentMode() {
        return this.mMode;
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public DrawPhase getDrawPhase() {
        return DrawPhase.ACTIVE_TRACK;
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public EffectParams getEffectParams() {
        return this.mParams;
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public final boolean isEnabled() {
        return this.mMode != LoadingMode.NONE;
    }

    public final void release() {
        stopInitialLoading(true);
        stopBuffering();
        this.mMode = LoadingMode.NONE;
        this.mInitialSpringAnim = null;
        this.mBufferingSpringAnim = null;
        this.mCachedGradient = null;
        this.mThrottleSeekBarTrackLengthPx = 0.0f;
        this.mLoadingClipPathGeomCacheValid = false;
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public void setEffectParams(EffectParams effectParams) {
        if (effectParams instanceof LoadingEffectParams) {
            this.mParams = (LoadingEffectParams) effectParams;
        }
    }

    public final boolean shouldSkipLoadingInvalidate(float f, float f2) {
        float f3 = this.mThrottleSeekBarTrackLengthPx;
        float gradientLengthRatio = f3 <= 0.0f ? 0.0f : (this.mParams.getGradientLengthRatio() * f3) + f3;
        return gradientLengthRatio > 0.0f && !Float.isNaN(f2) && Math.abs(f - f2) * gradientLengthRatio < 1.0f;
    }

    public final void startBuffering() {
        this.mMode = LoadingMode.BUFFERING;
        COUISpringAnimation cOUISpringAnimation = this.mBufferingSpringAnim;
        if (cOUISpringAnimation != null) {
            if (cOUISpringAnimation.mRunning) {
                return;
            }
            cOUISpringAnimation.getClass();
            cOUISpringAnimation.setStartValue(0.0f);
            COUISpringAnimation cOUISpringAnimation2 = this.mBufferingSpringAnim;
            cOUISpringAnimation2.getClass();
            cOUISpringAnimation2.animateToFinalPosition(10000.0f);
            return;
        }
        FloatValueHolder floatValueHolder = new FloatValueHolder(0.0f);
        COUISpringForce cOUISpringForce = new COUISpringForce();
        COUIIntentSeekBarParams cOUIIntentSeekBarParams = COUIIntentSeekBarParamsExtKt.get(COUIIntentSeekBarParams.Companion);
        cOUISpringForce.setResponse(cOUIIntentSeekBarParams.getBufferingSpring().getResponse());
        cOUISpringForce.setBounce(cOUIIntentSeekBarParams.getBufferingSpring().getBounce());
        COUISpringAnimation spring = new COUISpringAnimation(floatValueHolder).setSpring(cOUISpringForce);
        this.mBufferingSpringAnim = spring;
        int i = 0;
        if (spring != null) {
            LoadingEffectRenderer$$ExternalSyntheticLambda0 loadingEffectRenderer$$ExternalSyntheticLambda0 = new LoadingEffectRenderer$$ExternalSyntheticLambda0(i);
            loadingEffectRenderer$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            spring.addUpdateListener(loadingEffectRenderer$$ExternalSyntheticLambda0);
        }
        COUISpringAnimation cOUISpringAnimation3 = this.mBufferingSpringAnim;
        if (cOUISpringAnimation3 != null) {
            LoadingEffectRenderer$$ExternalSyntheticLambda1 loadingEffectRenderer$$ExternalSyntheticLambda1 = new LoadingEffectRenderer$$ExternalSyntheticLambda1(i);
            loadingEffectRenderer$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation3.addEndListener(loadingEffectRenderer$$ExternalSyntheticLambda1);
        }
        COUISpringAnimation cOUISpringAnimation4 = this.mBufferingSpringAnim;
        if (cOUISpringAnimation4 != null) {
        }
        COUISpringAnimation cOUISpringAnimation5 = this.mBufferingSpringAnim;
        if (cOUISpringAnimation5 != null) {
            cOUISpringAnimation5.animateToFinalPosition(10000.0f);
        }
    }

    public final void startInitialLoading() {
        this.mMode = LoadingMode.INITIAL;
        ensureInitialSpringAnimCreated();
        COUISpringAnimation cOUISpringAnimation = this.mInitialSpringAnim;
        if (cOUISpringAnimation == null) {
            return;
        }
        if (!cOUISpringAnimation.mRunning || this.mInitialTailActive) {
            cOUISpringAnimation.cancel();
            cOUISpringAnimation.setStartValue(0.0f);
            cOUISpringAnimation.animateToFinalPosition(10000.0f);
        }
    }

    public final void stopBuffering() {
        COUISpringAnimation cOUISpringAnimation = this.mBufferingSpringAnim;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        this.mBufferingProgress = 0.0f;
        this.mLastBufferingProgressAtInvalidate = Float.NaN;
        this.mThrottleSeekBarTrackLengthPx = 0.0f;
        this.mLoadingClipPathGeomCacheValid = false;
        if (this.mMode == LoadingMode.BUFFERING) {
            this.mMode = LoadingMode.NONE;
        }
    }

    public final void stopInitialLoading(boolean z) {
        if (z) {
            this.mInitialTailActive = false;
            COUISpringAnimation cOUISpringAnimation = this.mInitialSpringAnim;
            if (cOUISpringAnimation != null) {
                cOUISpringAnimation.cancel();
            }
            this.mInitialProgress = 0.0f;
            this.mLastInitialProgressAtInvalidate = Float.NaN;
            this.mThrottleSeekBarTrackLengthPx = 0.0f;
            this.mLoadingClipPathGeomCacheValid = false;
            if (this.mMode == LoadingMode.INITIAL) {
                this.mMode = LoadingMode.NONE;
                return;
            }
            return;
        }
        if (this.mMode != LoadingMode.INITIAL) {
            COUISpringAnimation cOUISpringAnimation2 = this.mInitialSpringAnim;
            if (cOUISpringAnimation2 != null) {
                cOUISpringAnimation2.cancel();
            }
            if (this.mInitialTailActive) {
                return;
            }
            this.mInitialProgress = 0.0f;
            return;
        }
        ensureInitialSpringAnimCreated();
        if (this.mInitialProgress >= 0.99f) {
            this.mInitialProgress = 0.0f;
            this.mMode = LoadingMode.NONE;
            this.mInitialTailActive = false;
            return;
        }
        this.mInitialTailActive = true;
        this.mMode = LoadingMode.NONE;
        COUISpringAnimation cOUISpringAnimation3 = this.mInitialSpringAnim;
        if ((cOUISpringAnimation3 == null || !cOUISpringAnimation3.mRunning) && cOUISpringAnimation3 != null) {
            cOUISpringAnimation3.animateToFinalPosition(10000.0f);
        }
    }
}
