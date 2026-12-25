package com.android.systemui.wmshell;

import com.android.systemui.statusbar.phone.StatusBarWindowCallback;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class BubblesManager$$ExternalSyntheticLambda0 implements StatusBarWindowCallback {
    public /* synthetic */ BubblesManager f$0;

    @Override // com.android.systemui.statusbar.phone.StatusBarWindowCallback
    public final void onStateChanged(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        BubblesManager bubblesManager = this.f$0;
        if (z6 != bubblesManager.mPanelExpanded) {
            bubblesManager.mPanelExpanded = z6;
            bubblesManager.mBubbles.onNotificationPanelExpandedChanged(z6);
        }
        if (bubblesManager.mKeyguardShowing || !bubblesManager.mDreamingOrInPreview || z7) {
            return;
        }
        Executor executor = bubblesManager.mSysuiUiBgExecutor;
        BubblesManager$$ExternalSyntheticLambda1 bubblesManager$$ExternalSyntheticLambda1 = new BubblesManager$$ExternalSyntheticLambda1();
        bubblesManager$$ExternalSyntheticLambda1.f$0 = bubblesManager;
        VarHandle.storeStoreFence();
        executor.execute(bubblesManager$$ExternalSyntheticLambda1);
    }
}
