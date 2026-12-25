package com.coui.appcompat.seekbar.renderer;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import java.lang.invoke.VarHandle;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TexturedThumbRenderer extends StandardThumbRenderer {
    public static final Companion Companion = new Companion();
    private final View hostView;
    public boolean mIsEnabled;
    public float mLayerAGradientHeight;
    private LinearGradient mLayerAShader;
    private final Paint mLayerBBitmapPaint;
    private Bitmap mLayerBCacheBitmap;
    private final Path mLayerBClipPath;
    private final RectF mLayerBDstRect;
    private final Paint mLayerBFillPaint;
    private final Paint mLayerBShadowPaint;
    public float mLayerCAlpha;
    private final Paint mLayerCPaint;
    private COUISpringAnimation mLayerCSpringAnim;
    private COUISpringForce mLayerCSpringForce;
    public float mTextureAlpha;
    private COUISpringAnimation mTextureSpringAnim;
    private final RectF mTextureRect = new RectF();
    private final Paint mLayerAPaint = new Paint(1);
    private final Matrix mLayerAShaderMatrix = new Matrix();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static void $r8$lambda$F9S19R_JYR7jRMhYb4KsdGq4aM8(TexturedThumbRenderer texturedThumbRenderer, float f) {
        texturedThumbRenderer.mTextureAlpha = RangesKt___RangesKt.coerceIn(f / 100.0f, 0.0f, 1.0f);
        texturedThumbRenderer.hostView.invalidate();
    }

    /* renamed from: $r8$lambda$jZ6W6I91-ufVQXmXmF1QgTxL14E, reason: not valid java name */
    public static void m8930$r8$lambda$jZ6W6I91ufVQXmXmF1QgTxL14E(TexturedThumbRenderer texturedThumbRenderer, float f) {
        texturedThumbRenderer.mLayerCAlpha = RangesKt___RangesKt.coerceIn(f / 100.0f, 0.0f, 1.0f);
        texturedThumbRenderer.hostView.invalidate();
    }

    public TexturedThumbRenderer(View view) {
        this.hostView = view;
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#77FFFFFF"));
        this.mLayerBFillPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(10.0f);
        paint2.setColor(0);
        paint2.setShadowLayer(5.0f, 0.0f, 0.4f, -1);
        this.mLayerBShadowPaint = paint2;
        this.mLayerBClipPath = new Path();
        this.mLayerBBitmapPaint = new Paint(3);
        this.mLayerBDstRect = new RectF();
        Paint paint3 = new Paint(1);
        paint3.setColor(-1);
        this.mLayerCPaint = paint3;
    }

    public final void cancelAnimations() {
        COUISpringAnimation cOUISpringAnimation = this.mTextureSpringAnim;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        this.mTextureSpringAnim = null;
        COUISpringAnimation cOUISpringAnimation2 = this.mLayerCSpringAnim;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.cancel();
        }
        this.mLayerCSpringAnim = null;
        this.mLayerCSpringForce = null;
        this.mLayerAShader = null;
        Bitmap bitmap = this.mLayerBCacheBitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.mLayerBCacheBitmap = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00da  */
    @Override // com.coui.appcompat.seekbar.renderer.StandardThumbRenderer, com.coui.appcompat.seekbar.renderer.IThumbRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void drawThumb(android.graphics.Canvas r21, com.coui.appcompat.seekbar.core.SeekBarState r22) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.seekbar.renderer.TexturedThumbRenderer.drawThumb(android.graphics.Canvas, com.coui.appcompat.seekbar.core.SeekBarState):void");
    }

    public final void setEnabled(boolean z) {
        if (this.mIsEnabled == z) {
            return;
        }
        this.mIsEnabled = z;
        if (z) {
            return;
        }
        COUISpringAnimation cOUISpringAnimation = this.mTextureSpringAnim;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        COUISpringAnimation cOUISpringAnimation2 = this.mLayerCSpringAnim;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.cancel();
        }
        this.mTextureAlpha = 0.0f;
        this.mLayerCAlpha = 0.0f;
        this.hostView.invalidate();
    }

    public final void startLayerCAlphaAnim(float f, float f2, float f3) {
        if (this.mLayerCSpringAnim == null) {
            COUISpringForce cOUISpringForce = new COUISpringForce();
            cOUISpringForce.setBounce(0.0f);
            this.mLayerCSpringForce = cOUISpringForce;
            COUISpringAnimation spring = new COUISpringAnimation(new FloatValueHolder(0.0f)).setSpring(cOUISpringForce);
            this.mLayerCSpringAnim = spring;
            if (spring != null) {
                TexturedThumbRenderer$$ExternalSyntheticLambda0 texturedThumbRenderer$$ExternalSyntheticLambda0 = new TexturedThumbRenderer$$ExternalSyntheticLambda0(0);
                texturedThumbRenderer$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                spring.addUpdateListener(texturedThumbRenderer$$ExternalSyntheticLambda0);
            }
        }
        COUISpringAnimation cOUISpringAnimation = this.mLayerCSpringAnim;
        if (cOUISpringAnimation == null) {
            return;
        }
        if (cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.cancel();
        }
        COUISpringForce cOUISpringForce2 = this.mLayerCSpringForce;
        if (cOUISpringForce2 != null) {
            cOUISpringForce2.setResponse(f3);
        }
        cOUISpringAnimation.setStartValue(f * 100.0f);
        cOUISpringAnimation.animateToFinalPosition(f2 * 100.0f);
    }

    public final void startTextureAlphaAnim(float f) {
        if (this.mTextureSpringAnim == null) {
            COUISpringForce cOUISpringForce = new COUISpringForce();
            cOUISpringForce.setResponse(0.3f);
            cOUISpringForce.setBounce(0.0f);
            COUISpringAnimation spring = new COUISpringAnimation(new FloatValueHolder(0.0f)).setSpring(cOUISpringForce);
            this.mTextureSpringAnim = spring;
            if (spring != null) {
                TexturedThumbRenderer$$ExternalSyntheticLambda0 texturedThumbRenderer$$ExternalSyntheticLambda0 = new TexturedThumbRenderer$$ExternalSyntheticLambda0(1);
                texturedThumbRenderer$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                spring.addUpdateListener(texturedThumbRenderer$$ExternalSyntheticLambda0);
            }
        }
        COUISpringAnimation cOUISpringAnimation = this.mTextureSpringAnim;
        if (cOUISpringAnimation == null) {
            return;
        }
        if (cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.cancel();
        }
        cOUISpringAnimation.setStartValue(this.mTextureAlpha * 100.0f);
        cOUISpringAnimation.animateToFinalPosition(f * 100.0f);
    }
}
