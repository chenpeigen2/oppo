package com.android.systemui.theme;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ThemeOverlayControllerExImpl$debouncedReevaluateRunnable$1 implements Runnable {
    public /* synthetic */ ThemeOverlayControllerExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        Consumer consumer;
        Object obj = this.this$0.reevaluateLock;
        ThemeOverlayControllerExImpl themeOverlayControllerExImpl = this.this$0;
        synchronized (obj) {
            z = themeOverlayControllerExImpl.pendingForceReload;
            themeOverlayControllerExImpl.pendingForceReload = false;
            consumer = themeOverlayControllerExImpl.debouncedApply;
        }
        if (consumer != null) {
            consumer.accept(Boolean.valueOf(z));
        }
    }
}
