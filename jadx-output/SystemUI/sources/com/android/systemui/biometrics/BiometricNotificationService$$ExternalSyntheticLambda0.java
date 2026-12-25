package com.android.systemui.biometrics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BiometricNotificationService$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BiometricNotificationService f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ String f$3;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.showNotification("face_action_show_reenroll_dialog", this.f$1, this.f$2, this.f$3, 1, false);
                break;
            default:
                BiometricNotificationService biometricNotificationService = this.f$0;
                biometricNotificationService.showNotification("fingerprint_action_show_reenroll_dialog", this.f$1, this.f$2, this.f$3, 2, biometricNotificationService.mIsFingerprintReenrollForced);
                break;
        }
    }
}
