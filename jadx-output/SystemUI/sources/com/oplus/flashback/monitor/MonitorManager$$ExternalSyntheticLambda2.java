package com.oplus.flashback.monitor;

import com.oplus.flashback.model.data.FlashViewsImpl;
import com.oplus.flashback.monitor.MonitorManager;
import com.oplus.flashbackmsgsdk.IMonitorListener;
import org.json.JSONException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MonitorManager$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ MonitorManager$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$r8$classId) {
            case 0:
                ((MonitorManager) this.f$0).handleSendViewEvent((FlashViewsImpl) this.f$1, this.f$2);
                break;
            case 1:
                ((MonitorManager.AnonymousClass2) this.f$0).lambda$registerTagListener$3(this.f$2, (IMonitorListener) this.f$1);
                break;
            default:
                ((MonitorManager.AnonymousClass2) this.f$0).lambda$unregisterTagListener$4(this.f$2, (IMonitorListener) this.f$1);
                break;
        }
    }
}
