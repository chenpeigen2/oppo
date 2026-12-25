package com.android.systemui.brightness.domain.model;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GammaBrightness {
    public int value;

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m5536toStringimpl(int i) {
        return ActionsConstraints$$ExternalSyntheticOutline0.m(i, "GammaBrightness(value=", ")");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GammaBrightness) && this.value == ((GammaBrightness) obj).value;
    }

    public final int getValue() {
        return this.value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return m5536toStringimpl(this.value);
    }
}
