package com.oplus.systemui.notification.base.radius;

import com.oplus.posteffect.params.CornerParams;
import com.oplus.posteffect.params.CornerType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SmoothRoundEx {
    public static final SmoothRoundEx INSTANCE = new SmoothRoundEx();
    private static final Lazy DEVICE_SUPPORT_SMOOTH$delegate = LazyKt__LazyJVMKt.lazy(new SmoothRoundEx$$ExternalSyntheticLambda0());
    public static final float defaultWeight = 1.1f;

    public final CornerParams createCapsuleCornerParams(float f) {
        return new CornerParams(CornerType.G2, f, 2.0f);
    }

    public final CornerParams createCornerParams(float f, boolean z) {
        return !z ? new CornerParams(CornerType.FULL, f, 1.0f) : new CornerParams(CornerType.CONIC, f, 1.1f);
    }

    public final CornerParams createDecoratorCornerParams(float f) {
        return new CornerParams(CornerType.G2, f, 1.0f);
    }

    public final CornerParams createMetaBallsCornerParams(float f) {
        return new CornerParams(CornerType.CONIC, f, 1.1f);
    }

    public final boolean getDEVICE_SUPPORT_SMOOTH() {
        return ((Boolean) DEVICE_SUPPORT_SMOOTH$delegate.getValue()).booleanValue();
    }

    public final float getDefaultWeight() {
        return defaultWeight;
    }
}
