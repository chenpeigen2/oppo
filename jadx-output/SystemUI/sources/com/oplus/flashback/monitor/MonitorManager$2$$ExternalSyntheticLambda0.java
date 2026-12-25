package com.oplus.flashback.monitor;

import com.oplus.flashback.monitor.MonitorManager;
import com.oplus.flashbackmsgsdk.IMonitorListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MonitorManager$2$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MonitorManager.AnonymousClass2 f$0;
    public /* synthetic */ IMonitorListener f$1;

    public /* synthetic */ MonitorManager$2$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$unregisterListener$2(this.f$1);
                break;
            default:
                this.f$0.lambda$registerListener$0(this.f$1);
                break;
        }
    }
}
