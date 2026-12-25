package com.android.systemui.statusbar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.keyguard.logging.ScrimLogger;
import com.android.systemui.shade.TouchLogger;
import com.android.systemui.util.ColorUtilKt;
import java.util.function.Consumer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LightRevealScrim extends View {
    private final Paint gradientPaint;
    public float interpolatedRevealAmount;
    public boolean isScrimOpaque;
    private Consumer<Boolean> isScrimOpaqueChangedListener;
    private final String logString;
    public float revealAmount;
    private LightRevealEffect revealEffect;
    private PointF revealGradientCenter;
    public int revealGradientEndColor;
    public float revealGradientEndColorAlpha;
    public float revealGradientHeight;
    public float revealGradientWidth;
    private ScrimLogger scrimLogger;
    private final Matrix shaderGradientMatrix;
    public float startColorAlpha;
    public int viewHeight;
    public int viewWidth;

    public LightRevealScrim(Context context, AttributeSet attributeSet, Integer num, Integer num2) {
        super(context, attributeSet);
        String simpleName = Reflection.getOrCreateKotlinClass(LightRevealScrim.class).getSimpleName();
        simpleName.getClass();
        this.logString = PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(hashCode(), simpleName, "@");
        this.revealAmount = 1.0f;
        this.revealEffect = LiftReveal.INSTANCE;
        this.revealGradientCenter = new PointF();
        this.viewWidth = num != null ? num.intValue() : 0;
        this.viewHeight = num2 != null ? num2.intValue() : 0;
        this.revealGradientEndColor = -16777216;
        this.interpolatedRevealAmount = 1.0f;
        Paint paint = new Paint();
        paint.setShader(new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.gradientPaint = paint;
        this.shaderGradientMatrix = new Matrix();
        this.revealEffect.setRevealAmountOnScrim(this.revealAmount, this);
        setPaintColorFilter();
        invalidate();
    }

    private final void setScrimOpaque(boolean z) {
        if (this.isScrimOpaque != z) {
            this.isScrimOpaque = z;
            Consumer<Boolean> consumer = this.isScrimOpaqueChangedListener;
            if (consumer != null) {
                consumer.accept(Boolean.valueOf(z));
            }
            ScrimLogger scrimLogger = this.scrimLogger;
            if (scrimLogger != null) {
                scrimLogger.d("LightRevealScrim", "isScrimOpaque", z + " on " + this.logString);
            }
        }
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return TouchLogger.Companion.logDispatchTouch("LightRevealScrim", motionEvent, super.dispatchTouchEvent(motionEvent));
    }

    public final float getInterpolatedRevealAmount() {
        return this.interpolatedRevealAmount;
    }

    public final float getRevealAmount() {
        return this.revealAmount;
    }

    public final LightRevealEffect getRevealEffect() {
        return this.revealEffect;
    }

    public final PointF getRevealGradientCenter() {
        return this.revealGradientCenter;
    }

    public final int getRevealGradientEndColor() {
        return this.revealGradientEndColor;
    }

    public final float getRevealGradientEndColorAlpha() {
        return this.revealGradientEndColorAlpha;
    }

    public final float getRevealGradientHeight() {
        return this.revealGradientHeight;
    }

    public final float getRevealGradientWidth() {
        return this.revealGradientWidth;
    }

    public final ScrimLogger getScrimLogger() {
        return this.scrimLogger;
    }

    public final float getStartColorAlpha() {
        return this.startColorAlpha;
    }

    public final int getViewHeight$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.viewHeight;
    }

    public final int getViewWidth$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.viewWidth;
    }

    public final Consumer<Boolean> isScrimOpaqueChangedListener() {
        return this.isScrimOpaqueChangedListener;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.revealGradientWidth <= 0.0f || this.revealGradientHeight <= 0.0f || this.revealAmount == 0.0f) {
            if (this.revealAmount < 1.0f) {
                canvas.drawColor(this.revealGradientEndColor);
                return;
            }
            return;
        }
        float f = this.startColorAlpha;
        if (f > 0.0f) {
            canvas.drawColor(ColorUtilKt.getColorWithAlpha(f, this.revealGradientEndColor));
        }
        Matrix matrix = this.shaderGradientMatrix;
        matrix.setScale(this.revealGradientWidth, this.revealGradientHeight, 0.0f, 0.0f);
        PointF pointF = this.revealGradientCenter;
        matrix.postTranslate(pointF.x, pointF.y);
        this.gradientPaint.getShader().setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.gradientPaint);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.viewWidth = getMeasuredWidth();
        this.viewHeight = getMeasuredHeight();
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        ScrimLogger scrimLogger = this.scrimLogger;
        if (scrimLogger != null) {
            scrimLogger.d("LightRevealScrim", "alpha", f + " on " + this.logString);
        }
        updateScrimOpaque();
    }

    public final void setInterpolatedRevealAmount(float f) {
        this.interpolatedRevealAmount = f;
    }

    public final void setPaintColorFilter() {
        this.gradientPaint.setColorFilter(new PorterDuffColorFilter(ColorUtilKt.getColorWithAlpha(this.revealGradientEndColorAlpha, this.revealGradientEndColor), PorterDuff.Mode.MULTIPLY));
    }

    public final void setRevealAmount(float f) {
        ScrimLogger scrimLogger;
        if (this.revealAmount == f) {
            return;
        }
        this.revealAmount = f;
        if ((f <= 0.0f || f >= 1.0f) && (scrimLogger = this.scrimLogger) != null) {
            scrimLogger.d("LightRevealScrim", "revealAmount", f + " on " + this.logString);
        }
        this.revealEffect.setRevealAmountOnScrim(f, this);
        updateScrimOpaque();
        TrackTracer.Companion companion = TrackTracer.Companion;
        int i = (int) (this.revealAmount * 100.0f);
        if (Trace.isEnabled()) {
            companion.instantForGroup("scrim", "light_reveal_amount " + this.logString, i);
        }
        invalidate();
    }

    public final void setRevealEffect(LightRevealEffect lightRevealEffect) {
        if (Intrinsics.areEqual(this.revealEffect, lightRevealEffect)) {
            return;
        }
        this.revealEffect = lightRevealEffect;
        lightRevealEffect.setRevealAmountOnScrim(this.revealAmount, this);
        ScrimLogger scrimLogger = this.scrimLogger;
        if (scrimLogger != null) {
            scrimLogger.d("LightRevealScrim", "revealEffect", lightRevealEffect + " on " + this.logString);
        }
        invalidate();
    }

    public final void setRevealGradientBounds(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        this.revealGradientWidth = f5;
        float f6 = f4 - f2;
        this.revealGradientHeight = f6;
        PointF pointF = this.revealGradientCenter;
        pointF.x = (f5 / 2.0f) + f;
        pointF.y = (f6 / 2.0f) + f2;
    }

    public final void setRevealGradientCenter(PointF pointF) {
        this.revealGradientCenter = pointF;
    }

    public final void setRevealGradientEndColor(int i) {
        if (this.revealGradientEndColor != i) {
            this.revealGradientEndColor = i;
            setPaintColorFilter();
        }
    }

    public final void setRevealGradientEndColorAlpha(float f) {
        if (this.revealGradientEndColorAlpha == f) {
            return;
        }
        this.revealGradientEndColorAlpha = f;
        setPaintColorFilter();
    }

    public final void setRevealGradientHeight(float f) {
        this.revealGradientHeight = f;
    }

    public final void setRevealGradientWidth(float f) {
        this.revealGradientWidth = f;
    }

    public final void setScrimLogger(ScrimLogger scrimLogger) {
        this.scrimLogger = scrimLogger;
    }

    public final void setScrimOpaqueChangedListener(Consumer<Boolean> consumer) {
        this.isScrimOpaqueChangedListener = consumer;
    }

    public final void setStartColorAlpha(float f) {
        if (this.startColorAlpha == f) {
            return;
        }
        this.startColorAlpha = f;
        invalidate();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        ScrimLogger scrimLogger = this.scrimLogger;
        if (scrimLogger != null) {
            scrimLogger.d("LightRevealScrim", "visibility", i + " on " + this.logString);
        }
        updateScrimOpaque();
    }

    public final void updateScrimOpaque() {
        setScrimOpaque(this.revealAmount == 0.0f && getAlpha() == 1.0f && getVisibility() == 0);
    }

    public LightRevealScrim(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null, null, 12, null);
    }

    public LightRevealScrim(Context context, AttributeSet attributeSet, Integer num) {
        this(context, attributeSet, num, null, 8, null);
    }

    public /* synthetic */ LightRevealScrim(Context context, AttributeSet attributeSet, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2);
    }

    public LightRevealScrim(Context context) {
        this(context, null, null, null, 14, null);
    }
}
