package com.oplus.systemui.statusbar.notification.helper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PrivacyHelperImpl$bgHandler$1$handleMessage$1 implements Runnable {
    public /* synthetic */ boolean $enabled;
    public /* synthetic */ boolean $listChanged;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PrivacyHelperImpl this$0;

    public /* synthetic */ PrivacyHelperImpl$bgHandler$1$handleMessage$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.setAppLockEnabledInner(this.$enabled);
                if (this.$listChanged && this.this$0.getAppLockEnabled()) {
                    this.this$0.notifyAppEncryptListener();
                    break;
                }
                break;
            default:
                this.this$0.setAppHiddenEnabled(this.$enabled);
                if (this.$listChanged) {
                    PrivacyHelperImpl privacyHelperImpl = this.this$0;
                    if (privacyHelperImpl.appHiddenEnabled) {
                        privacyHelperImpl.notifyAppHideListener();
                        break;
                    }
                }
                break;
        }
    }
}
