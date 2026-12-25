package com.oplus.splitscreen;

import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SplitScreenDefer {
    public final AtomicInteger mDeferCount = new AtomicInteger(0);
    public String mLastCallSite;

    public final void reset() {
        if (this.mDeferCount.get() > 0) {
            ConstraintSet$$ExternalSyntheticOutline0.m(new StringBuilder("defer leak, Have you called continue already?, lastCallSite="), this.mLastCallSite, "SplitScreenDefer");
        }
        this.mDeferCount.set(0);
    }
}
