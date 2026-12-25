package com.oplus.flashback.monitor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MonitorManager$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MonitorManager f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        MonitorManager monitorManager = this.f$0;
        switch (i) {
            case 0:
                monitorManager.queryMasterSwitch();
                break;
            case 1:
                monitorManager.queryDomainSwitch();
                break;
            default:
                monitorManager.registerAndQuerySwitchStateForAutoNavi();
                break;
        }
    }
}
