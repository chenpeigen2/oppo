package com.oplus.systemui.keyguard.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.MathUtils;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController;
import com.oplus.keyguard.ui.OplusKeyguardStyleClock;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class CustomOplusKeyguardStyleClock extends OplusKeyguardStyleClock {
    public static final Companion Companion = new Companion();
    private static final String TAG = "CustomOplusKeyguardStyleClock";
    public float extraAlpha;
    private Float faceBouncerAlphaLimit;
    public float innerAlpha;
    private IKeyguardStyleClockController keyguardStyleClockController;
    public float lastLiveClockRedrawAlpha;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public CustomOplusKeyguardStyleClock(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 8, 0);
        this.extraAlpha = 1.0f;
        this.innerAlpha = getAlpha();
        this.lastLiveClockRedrawAlpha = -1.0f;
    }

    private final float getBlendAlpha() {
        return this.innerAlpha * this.extraAlpha;
    }

    public final float getExtraAlpha() {
        return this.extraAlpha;
    }

    public final Float getFaceBouncerAlphaLimit() {
        return this.faceBouncerAlphaLimit;
    }

    public final float getInnerAlpha() {
        return this.innerAlpha;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        OplusKeyguardDependencyEx oplusKeyguardDependencyEx = (OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class);
        if (oplusKeyguardDependencyEx != null) {
            this.keyguardStyleClockController = oplusKeyguardDependencyEx.getKeyguardStyleClockController();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.keyguardStyleClockController = null;
        this.lastLiveClockRedrawAlpha = -1.0f;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        float blendAlpha;
        this.extraAlpha = f;
        Float f2 = this.faceBouncerAlphaLimit;
        if (f2 != null) {
            blendAlpha = Math.min(getBlendAlpha(), f2.floatValue());
            this.faceBouncerAlphaLimit = Float.valueOf(blendAlpha);
        } else {
            blendAlpha = getBlendAlpha();
        }
        super.setAlpha(blendAlpha);
        IKeyguardStyleClockController iKeyguardStyleClockController = this.keyguardStyleClockController;
        if (iKeyguardStyleClockController == null || blendAlpha == this.lastLiveClockRedrawAlpha) {
            return;
        }
        this.lastLiveClockRedrawAlpha = blendAlpha;
        if (iKeyguardStyleClockController != null) {
            iKeyguardStyleClockController.requestLiveClockMirrorRedraw();
        }
    }

    public final void setFaceBouncerAlphaLimit(Float f) {
        this.faceBouncerAlphaLimit = f;
    }

    public final void setInnerAlpha(float f) {
        this.innerAlpha = MathUtils.constrain(f, 0.0f, 1.0f);
        setAlpha(this.extraAlpha);
    }

    public CustomOplusKeyguardStyleClock(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ CustomOplusKeyguardStyleClock(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public CustomOplusKeyguardStyleClock(Context context) {
        this(context, null, 0, 6, null);
    }
}
