package com.coui.animatekit.progressive.internal;

import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ProgressiveProgressDriver {
    private Function1 callback;
    public int fromOffset;
    public float logicalOffset;
    public int toOffset;

    public final void configure(int i, int i2, Function1 function1) {
        this.fromOffset = i;
        this.toOffset = i2;
        this.callback = function1;
    }

    public final float getLogicalOffset() {
        return this.logicalOffset;
    }

    public final void onAnimatedValue(float f) {
        Function1 function1;
        this.logicalOffset = f;
        int i = this.toOffset;
        int i2 = this.fromOffset;
        float f2 = i - i2;
        if (f2 == 0.0f || (function1 = this.callback) == null) {
            return;
        }
        function1.invoke(Float.valueOf(RangesKt___RangesKt.coerceIn((f - i2) / f2, 0.0f, 1.0f)));
    }
}
