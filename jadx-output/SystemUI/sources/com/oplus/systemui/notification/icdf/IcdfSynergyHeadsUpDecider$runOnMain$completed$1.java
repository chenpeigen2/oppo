package com.oplus.systemui.notification.icdf;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IcdfSynergyHeadsUpDecider$runOnMain$completed$1 implements Runnable {
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ AtomicReference $shouldHeadsUp;
    public /* synthetic */ IcdfSynergyHeadsUpDecider this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.$shouldHeadsUp.set(Boolean.valueOf(this.this$0.shouldHeadsUpOnMain(this.$entry)));
    }
}
