package com.android.systemui.statusbar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardIndicationController$$ExternalSyntheticLambda9 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardIndicationController f$0;

    public /* synthetic */ KeyguardIndicationController$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        KeyguardIndicationController keyguardIndicationController = this.f$0;
        switch (i) {
            case 0:
                keyguardIndicationController.mWakeLock.setAcquired(false);
                break;
            case 1:
                KeyguardIndicationController.$r8$lambda$kY_OJMg0P0YPe8jtRliPLFlWn_w(keyguardIndicationController);
                break;
            default:
                KeyguardIndicationController.$r8$lambda$cSBiUbzIkKt7HlVCslOg7m2DSO4(keyguardIndicationController);
                break;
        }
    }
}
