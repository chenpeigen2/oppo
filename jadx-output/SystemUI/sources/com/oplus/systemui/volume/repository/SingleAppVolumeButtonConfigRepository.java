package com.oplus.systemui.volume.repository;

import android.content.Context;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SingleAppVolumeButtonConfigRepository {
    public static final Companion Companion = new Companion();
    public final int buttonSize;
    private final Context context;
    public final float density;
    public float edgeMargin;
    public final float escapeVelocity;
    public final float flingFriction;
    public final int gestureExclusionPadding;
    public final float springDamping;
    public final float springStiffness;
    public final int touchSlop;
    public final int velocityTimeUnit;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public SingleAppVolumeButtonConfigRepository(Context context) {
        this.context = context;
        float f = context.getResources().getDisplayMetrics().density;
        this.density = f;
        this.buttonSize = context.getResources().getDimensionPixelSize(R.dimen.volume_single_app_adjust_icon_height);
        this.edgeMargin = calculateEdgeMargin();
        this.gestureExclusionPadding = (int) (12.0f * f);
        this.touchSlop = (int) (f * 8.0f);
        this.springStiffness = 700.0f;
        this.springDamping = 0.85f;
        this.flingFriction = 1.9f;
        this.escapeVelocity = 750.0f;
        this.velocityTimeUnit = 1000;
    }

    public final float calculateEdgeMargin() {
        return this.density * (this.context.getResources().getConfiguration().orientation == 2 ? 40.0f : 10.0f);
    }

    public final int getButtonSize() {
        return this.buttonSize;
    }

    public final float getEdgeMargin() {
        return this.edgeMargin;
    }

    public final float getEscapeVelocity() {
        return this.escapeVelocity;
    }

    public final float getFlingFriction() {
        return this.flingFriction;
    }

    public final int getGestureExclusionPadding() {
        return this.gestureExclusionPadding;
    }

    public final float getSpringDamping() {
        return this.springDamping;
    }

    public final float getSpringStiffness() {
        return this.springStiffness;
    }

    public final int getTouchSlop() {
        return this.touchSlop;
    }

    public final int getVelocityTimeUnit() {
        return this.velocityTimeUnit;
    }
}
