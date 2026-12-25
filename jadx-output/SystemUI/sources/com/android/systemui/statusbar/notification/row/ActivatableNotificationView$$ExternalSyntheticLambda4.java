package com.android.systemui.statusbar.notification.row;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ActivatableNotificationView$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ ActivatableNotificationView f$0;
    public /* synthetic */ Runnable f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ActivatableNotificationView activatableNotificationView = this.f$0;
        Runnable runnable = this.f$1;
        activatableNotificationView.mFakeStartAppearAnimation = null;
        if (runnable != null) {
            runnable.run();
        }
        activatableNotificationView.onFakeAppearAnimationFinished();
    }
}
