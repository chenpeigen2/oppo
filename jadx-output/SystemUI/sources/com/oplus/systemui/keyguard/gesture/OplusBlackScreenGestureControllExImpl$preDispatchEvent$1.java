package com.oplus.systemui.keyguard.gesture;

import com.android.systemui.keyguard.OplusBlackScreenGestureEvent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBlackScreenGestureControllExImpl$preDispatchEvent$1 implements Runnable {
    public /* synthetic */ OplusBlackScreenGestureEvent $event;
    public /* synthetic */ OplusBlackScreenGestureControllExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (Intrinsics.areEqual(this.this$0.lastSingleTapEvent, this.$event)) {
            this.this$0.lastSingleTapEvent = null;
        }
    }
}
