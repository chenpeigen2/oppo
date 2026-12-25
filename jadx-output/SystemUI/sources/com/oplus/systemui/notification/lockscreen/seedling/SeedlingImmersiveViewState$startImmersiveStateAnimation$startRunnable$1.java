package com.oplus.systemui.notification.lockscreen.seedling;

import com.oplus.systemui.notification.lockscreen.seedling.ImmersiveViewEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SeedlingImmersiveViewState$startImmersiveStateAnimation$startRunnable$1 implements Runnable {
    public /* synthetic */ ImmersiveViewEntry.AnimationInfo $info;

    @Override // java.lang.Runnable
    public final void run() {
        this.$info.getAnimator().start();
        this.$info.setDelayRunnable(null);
    }
}
