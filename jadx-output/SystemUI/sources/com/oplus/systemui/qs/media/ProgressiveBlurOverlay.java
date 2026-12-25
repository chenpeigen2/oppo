package com.oplus.systemui.qs.media;

import android.content.Context;
import android.graphics.RenderEffect;
import android.util.AttributeSet;
import android.view.View;
import com.oplus.graphics.OplusRenderEffect;
import com.oplus.view.OplusViewBackgroundRenderEffect;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ProgressiveBlurOverlay extends View {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ProgressiveBlurOverlay";
    private Float pendingBlurProgress;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public /* synthetic */ ProgressiveBlurOverlay(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void applyGradientBlurWithProgress(float f) {
        Object objM10817constructorimpl;
        if (!isAttachedToWindow() || getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        try {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(OplusRenderEffect.createGradientBlurEffect(0.0f, f * 30.0f, true, f * 1.0f, 0, 0, 0), this);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            OplusNotificationLogger.logMediaPanel(TAG, "applyGradientBlurWithProgress fail=" + thM10818exceptionOrNullimpl);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        applyGradientBlurWithProgress(1.0f);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        Object objM10817constructorimpl;
        super.onDetachedFromWindow();
        try {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect((RenderEffect) null, this);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            OplusNotificationLogger.logMediaPanel(TAG, "resetSetMaterialBlur fail=" + thM10818exceptionOrNullimpl);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Float f = this.pendingBlurProgress;
        if (f == null) {
            applyGradientBlurWithProgress(1.0f);
            return;
        }
        float fFloatValue = f.floatValue();
        OplusNotificationLogger.logMediaPanel(TAG, "onSizeChanged: apply pendingBlurProgress=" + fFloatValue);
        applyGradientBlurWithProgress(fFloatValue);
        this.pendingBlurProgress = null;
    }

    public final void setBlurProgress(float f) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        if (getWidth() <= 0 || getHeight() <= 0) {
            this.pendingBlurProgress = Float.valueOf(fCoerceIn);
        } else {
            applyGradientBlurWithProgress(f);
        }
    }

    public ProgressiveBlurOverlay(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public ProgressiveBlurOverlay(Context context) {
        this(context, null, 0, 6, null);
    }

    public ProgressiveBlurOverlay(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setBackgroundColor(0);
    }
}
