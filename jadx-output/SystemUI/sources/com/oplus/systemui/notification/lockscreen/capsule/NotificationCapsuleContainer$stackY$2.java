package com.oplus.systemui.notification.lockscreen.capsule;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationCapsuleContainer$stackY$2 implements Runnable {
    public /* synthetic */ float $value;
    public /* synthetic */ NotificationCapsuleContainer this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Function1 stackYChangeListener = this.this$0.getStackYChangeListener();
        if (stackYChangeListener != null) {
            stackYChangeListener.invoke(Float.valueOf(this.$value));
        }
    }
}
