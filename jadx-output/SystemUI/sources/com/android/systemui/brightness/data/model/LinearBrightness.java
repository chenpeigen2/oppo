package com.android.systemui.brightness.data.model;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LinearBrightness {
    public float floatValue;

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ LinearBrightness m5524boximpl(float f) {
        LinearBrightness linearBrightness = new LinearBrightness();
        linearBrightness.floatValue = f;
        VarHandle.storeStoreFence();
        return linearBrightness;
    }

    /* renamed from: getLoggableString-impl, reason: not valid java name */
    public static final String m5525getLoggableStringimpl(float f) {
        return LinearBrightnessKt.formatBrightness(f);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m5526toStringimpl(float f) {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(f, "LinearBrightness(floatValue=", ")");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof LinearBrightness) && Float.compare(this.floatValue, ((LinearBrightness) obj).floatValue) == 0;
    }

    public final float getFloatValue() {
        return this.floatValue;
    }

    public final int hashCode() {
        return Float.hashCode(this.floatValue);
    }

    public final String toString() {
        return m5526toStringimpl(this.floatValue);
    }
}
