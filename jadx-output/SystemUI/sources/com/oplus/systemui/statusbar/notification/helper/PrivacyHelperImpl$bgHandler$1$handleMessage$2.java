package com.oplus.systemui.statusbar.notification.helper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PrivacyHelperImpl$bgHandler$1$handleMessage$2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PrivacyHelperImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                if (this.this$0.getAppLockEnabled()) {
                    this.this$0.notifyAppEncryptListener();
                    break;
                }
                break;
            case 1:
                PrivacyHelperImpl privacyHelperImpl = this.this$0;
                if (privacyHelperImpl.appHiddenEnabled) {
                    privacyHelperImpl.notifyAppHideListener();
                    break;
                }
                break;
            case 2:
                PrivacyHelperImpl.access$updateEncryptPkgs(this.this$0);
                PrivacyHelperImpl.access$updateHidePkgs(this.this$0);
                break;
            default:
                this.this$0.notifyAppEncryptListener();
                break;
        }
    }
}
