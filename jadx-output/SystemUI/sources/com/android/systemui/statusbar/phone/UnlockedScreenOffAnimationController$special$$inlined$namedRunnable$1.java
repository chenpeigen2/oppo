package com.android.systemui.statusbar.phone;

import android.os.TraceNameSupplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UnlockedScreenOffAnimationController$special$$inlined$namedRunnable$1 implements Runnable, TraceNameSupplier {
    public /* synthetic */ UnlockedScreenOffAnimationController this$0;

    public String getTraceName() {
        return "startLightReveal";
    }

    @Override // java.lang.Runnable
    public final void run() {
        UnlockedScreenOffAnimationController unlockedScreenOffAnimationController = this.this$0;
        unlockedScreenOffAnimationController.lightRevealAnimationPlaying = true;
        unlockedScreenOffAnimationController.lightRevealAnimator.start();
    }
}
