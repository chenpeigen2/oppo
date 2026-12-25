package com.android.systemui.statusbar.events;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PrivacyDotViewControllerImpl$configurationListener$1$onLayoutDirectionChanged$1 implements Runnable {
    public /* synthetic */ boolean $isRtl;
    public /* synthetic */ PrivacyDotViewControllerImpl this$0;
    public /* synthetic */ PrivacyDotViewControllerImpl$configurationListener$1 this$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.setCornerVisibilities(4);
        PrivacyDotViewControllerImpl$configurationListener$1 privacyDotViewControllerImpl$configurationListener$1 = this.this$1;
        PrivacyDotViewControllerImpl privacyDotViewControllerImpl = this.this$0;
        boolean z = this.$isRtl;
        synchronized (privacyDotViewControllerImpl$configurationListener$1) {
            privacyDotViewControllerImpl.setNextViewState(ViewState.copy$default(privacyDotViewControllerImpl.nextViewState, false, false, 0, false, false, false, false, null, null, null, null, z, 0, 0, 0, null, privacyDotViewControllerImpl.selectDesignatedCorner(privacyDotViewControllerImpl.nextViewState.getRotation(), z), null, 0, 0, 7856127));
        }
    }
}
