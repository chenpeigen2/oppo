package com.android.systemui.navigationbar.gestural;

import android.graphics.Region;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DisplayBackGestureHandlerImpl$gestureExclusionListener$1$onSystemGestureExclusionChanged$1 implements Runnable {
    public /* synthetic */ Region $systemGestureExclusion;
    public /* synthetic */ DisplayBackGestureHandlerImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.excludeRegion.set(this.$systemGestureExclusion);
    }
}
