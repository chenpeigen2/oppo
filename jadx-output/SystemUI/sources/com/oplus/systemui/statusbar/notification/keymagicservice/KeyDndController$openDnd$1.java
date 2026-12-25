package com.oplus.systemui.statusbar.notification.keymagicservice;

import com.android.systemui.statusbar.policy.ZenModeControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class KeyDndController$openDnd$1 implements Runnable {
    public /* synthetic */ KeyDndController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ((ZenModeControllerImpl) this.this$0.zenModeController).setZen("KeyDndController", null, 1);
    }
}
