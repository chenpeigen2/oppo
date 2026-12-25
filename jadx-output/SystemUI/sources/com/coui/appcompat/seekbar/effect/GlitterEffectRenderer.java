package com.coui.appcompat.seekbar.effect;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.seekbar.core.COUISeekBarCore;
import com.coui.appcompat.seekbar.core.SeekBarState;
import com.coui.appcompat.seekbar.effect.IEffectRenderer;
import com.coui.appcompat.seekbar.handler.HorizontalOrientationHandler;
import com.coui.appcompat.seekbar.handler.IOrientationHandler;
import java.lang.invoke.VarHandle;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GlitterEffectRenderer implements IEffectRenderer {
    public static final Companion Companion = new Companion();
    public int mCurGlitterEffectAlpha;
    public float mCurGlitterEffectValue;
    private COUISpringAnimation mGlitterEffectAnim;
    private Paint mGlitterPaint;
    private final RectF mLastGradientRect;
    private LinearGradient mMaxToMinLinearGradient;
    private LinearGradient mMinToMaxLinearGradient;
    private GlitterEffectParams mParams;
    private final RectF mProgressRect;
    private View mView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static void $r8$lambda$q4rc51KGL7RMAPX6ig6110KlSdM(GlitterEffectRenderer glitterEffectRenderer, float f) {
        glitterEffectRenderer.mCurGlitterEffectValue = f;
        glitterEffectRenderer.mCurGlitterEffectAlpha = MathKt.roundToInt((1.0d - Math.exp((-(Math.log(85.0d) / 360.0d)) * f)) * 255.0d);
        View view = glitterEffectRenderer.mView;
        if (view != null) {
            view.invalidate();
        }
    }

    public GlitterEffectRenderer() {
        GlitterEffectParams glitterEffectParams = new GlitterEffectParams();
        glitterEffectParams.minColor = 16777215;
        glitterEffectParams.maxColor = -1593835521;
        glitterEffectParams.scale = 1.0f;
        glitterEffectParams.duration = 1000L;
        this.mParams = glitterEffectParams;
        this.mGlitterPaint = new Paint(1);
        this.mProgressRect = new RectF();
        this.mLastGradientRect = new RectF();
    }

    public final void cancelAnimation() {
        COUISpringAnimation cOUISpringAnimation = this.mGlitterEffectAnim;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        this.mView = null;
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public void drawEffect(Canvas canvas, SeekBarState seekBarState, float f) {
        COUISeekBarCore view;
        IOrientationHandler mOrientationHandler;
        if (!seekBarState.getShowGlitterEffect() || (view = seekBarState.getView()) == null || (mOrientationHandler = view.getMOrientationHandler()) == null) {
            return;
        }
        ((HorizontalOrientationHandler) mOrientationHandler).calculateProgressRect(this.mProgressRect, seekBarState);
        if (seekBarState.isStartFromMiddle && seekBarState.isRtl && seekBarState.getScale() >= 1.0f) {
            setMaxToMinLinearGradient();
        } else if (seekBarState.isStartFromMiddle && seekBarState.isRtl && seekBarState.getScale() <= 0.0f) {
            setMinToMaxLinearGradient();
        } else if (seekBarState.isStartFromMiddle && !seekBarState.isRtl && seekBarState.getScale() >= 1.0f) {
            setMinToMaxLinearGradient();
        } else if (seekBarState.isStartFromMiddle && !seekBarState.isRtl && seekBarState.getScale() <= 0.0f) {
            setMaxToMinLinearGradient();
        } else if (!seekBarState.isStartFromMiddle && seekBarState.isRtl && seekBarState.getScale() >= 1.0f) {
            setMaxToMinLinearGradient();
        } else if (!seekBarState.isStartFromMiddle && !seekBarState.isRtl && seekBarState.getScale() >= 1.0f) {
            setMinToMaxLinearGradient();
        }
        if (this.mGlitterPaint.getShader() == null) {
            return;
        }
        this.mGlitterPaint.setAlpha((int) (this.mParams.getIntensity() * this.mCurGlitterEffectAlpha));
        canvas.drawRoundRect(this.mProgressRect, seekBarState.getProgressHeight() / 2.0f, seekBarState.getProgressHeight() / 2.0f, this.mGlitterPaint);
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public DrawPhase getDrawPhase() {
        return IEffectRenderer.DefaultImpls.getDrawPhase(this);
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public EffectParams getEffectParams() {
        return this.mParams;
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public final boolean isEnabled() {
        return true;
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public void setEffectParams(EffectParams effectParams) {
        if (effectParams instanceof GlitterEffectParams) {
            this.mParams = (GlitterEffectParams) effectParams;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setMaxToMinLinearGradient() {
        /*
            r9 = this;
            android.graphics.LinearGradient r0 = r9.mMaxToMinLinearGradient
            if (r0 == 0) goto L19
            android.graphics.RectF r0 = r9.mProgressRect
            float r1 = r0.left
            android.graphics.RectF r2 = r9.mLastGradientRect
            float r3 = r2.left
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L19
            float r0 = r0.right
            float r1 = r2.right
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L19
            goto L3d
        L19:
            android.graphics.LinearGradient r1 = new android.graphics.LinearGradient
            android.graphics.RectF r0 = r9.mProgressRect
            float r2 = r0.left
            float r4 = r0.right
            com.coui.appcompat.seekbar.effect.GlitterEffectParams r0 = r9.mParams
            int r6 = r0.getMaxColor()
            com.coui.appcompat.seekbar.effect.GlitterEffectParams r0 = r9.mParams
            int r7 = r0.getMinColor()
            android.graphics.Shader$TileMode r8 = android.graphics.Shader.TileMode.CLAMP
            r3 = 0
            r5 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r9.mMaxToMinLinearGradient = r1
            android.graphics.RectF r0 = r9.mLastGradientRect
            android.graphics.RectF r1 = r9.mProgressRect
            r0.set(r1)
        L3d:
            android.graphics.Paint r0 = r9.mGlitterPaint
            android.graphics.LinearGradient r9 = r9.mMaxToMinLinearGradient
            r0.setShader(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.seekbar.effect.GlitterEffectRenderer.setMaxToMinLinearGradient():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setMinToMaxLinearGradient() {
        /*
            r9 = this;
            android.graphics.LinearGradient r0 = r9.mMinToMaxLinearGradient
            if (r0 == 0) goto L19
            android.graphics.RectF r0 = r9.mProgressRect
            float r1 = r0.left
            android.graphics.RectF r2 = r9.mLastGradientRect
            float r3 = r2.left
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L19
            float r0 = r0.right
            float r1 = r2.right
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L19
            goto L3d
        L19:
            android.graphics.LinearGradient r1 = new android.graphics.LinearGradient
            android.graphics.RectF r0 = r9.mProgressRect
            float r2 = r0.left
            float r4 = r0.right
            com.coui.appcompat.seekbar.effect.GlitterEffectParams r0 = r9.mParams
            int r6 = r0.getMinColor()
            com.coui.appcompat.seekbar.effect.GlitterEffectParams r0 = r9.mParams
            int r7 = r0.getMaxColor()
            android.graphics.Shader$TileMode r8 = android.graphics.Shader.TileMode.CLAMP
            r3 = 0
            r5 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r9.mMinToMaxLinearGradient = r1
            android.graphics.RectF r0 = r9.mLastGradientRect
            android.graphics.RectF r1 = r9.mProgressRect
            r0.set(r1)
        L3d:
            android.graphics.Paint r0 = r9.mGlitterPaint
            android.graphics.LinearGradient r9 = r9.mMinToMaxLinearGradient
            r0.setShader(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.seekbar.effect.GlitterEffectRenderer.setMinToMaxLinearGradient():void");
    }

    public final void startAnimation(View view, float f) {
        if (this.mGlitterEffectAnim == null) {
            FloatValueHolder floatValueHolder = new FloatValueHolder(0.0f);
            COUISpringAnimation spring = new COUISpringAnimation(floatValueHolder).setSpring(ChildHelper$$ExternalSyntheticOutline0.m(0.0f, 0.6f));
            this.mGlitterEffectAnim = spring;
            if (spring != null) {
                GlitterEffectRenderer$$ExternalSyntheticLambda0 glitterEffectRenderer$$ExternalSyntheticLambda0 = new GlitterEffectRenderer$$ExternalSyntheticLambda0();
                glitterEffectRenderer$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                spring.addUpdateListener(glitterEffectRenderer$$ExternalSyntheticLambda0);
            }
        }
        this.mView = view;
        COUISpringAnimation cOUISpringAnimation = this.mGlitterEffectAnim;
        if (cOUISpringAnimation != null) {
        }
        COUISpringAnimation cOUISpringAnimation2 = this.mGlitterEffectAnim;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.animateToFinalPosition(0.0f);
        }
        COUISpringAnimation cOUISpringAnimation3 = this.mGlitterEffectAnim;
        if (cOUISpringAnimation3 != null) {
        }
    }
}
