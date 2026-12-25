package com.oplus.systemui.qs.tiles;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusCellularTile$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusCellularTile f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        OplusCellularTile oplusCellularTile = this.f$0;
        switch (i) {
            case 0:
                oplusCellularTile.mKeyguardUpdateMonitor.registerCallback(oplusCellularTile.mCallback);
                break;
            case 1:
                oplusCellularTile.executeMobileDataToggle();
                break;
            default:
                oplusCellularTile.mKeyguardUpdateMonitor.removeCallback(oplusCellularTile.mCallback);
                break;
        }
    }
}
