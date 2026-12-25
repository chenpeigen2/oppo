package com.coui.component.responsiveui.unit;

import android.content.Context;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Dp {
    public static final Companion Companion = new Companion(null);
    public final float value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final Dp pixel2Dp(Context context, int i) {
            return DpKt.pixel2Dp(i, context);
        }
    }

    public Dp(float f) {
        this.value = f;
    }

    public final int compareTo(Dp dp) {
        return Float.compare(this.value, dp.value);
    }

    public final Dp div(Dp dp) {
        return new Dp(this.value / dp.value);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Dp.class == obj.getClass() && Float.compare(this.value, ((Dp) obj).value) == 0;
    }

    public final float getValue() {
        return this.value;
    }

    public int hashCode() {
        return Float.hashCode(this.value);
    }

    public final Dp minus(Dp dp) {
        return new Dp(this.value - dp.value);
    }

    public final Dp plus(Dp dp) {
        return new Dp(this.value + dp.value);
    }

    public final float toPixel(Context context) {
        return this.value * context.getResources().getDisplayMetrics().density;
    }

    public String toString() {
        return DpCornerSize$$ExternalSyntheticOutline0.m(this.value, " dp", new StringBuilder());
    }
}
