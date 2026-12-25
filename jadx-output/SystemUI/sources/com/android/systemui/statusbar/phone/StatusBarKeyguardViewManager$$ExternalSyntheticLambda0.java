package com.android.systemui.statusbar.phone;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class StatusBarKeyguardViewManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarKeyguardViewManager f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.f$0;
        switch (i) {
            case 0:
                statusBarKeyguardViewManager.reset(true);
                break;
            case 1:
                statusBarKeyguardViewManager.hideBouncer(false);
                if (!statusBarKeyguardViewManager.mScrimBlurStateUtils.getFrontScrimBlurAnimRunning()) {
                    statusBarKeyguardViewManager.updateStates();
                    break;
                }
                break;
            default:
                statusBarKeyguardViewManager.mNotificationShadeWindowController.setKeyguardFadingAway(false);
                break;
        }
    }
}
