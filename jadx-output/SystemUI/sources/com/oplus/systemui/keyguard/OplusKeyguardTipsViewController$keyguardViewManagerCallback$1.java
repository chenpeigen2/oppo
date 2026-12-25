package com.oplus.systemui.keyguard;

import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardTipsViewController$keyguardViewManagerCallback$1 implements StatusBarKeyguardViewManager.KeyguardViewManagerCallback {
    public /* synthetic */ OplusKeyguardTipsViewController this$0;

    @Override // com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager.KeyguardViewManagerCallback
    public final void onQSExpansionChanged(float f) {
        OplusKeyguardTipsViewController oplusKeyguardTipsViewController = this.this$0;
        if (f <= 0.0f && oplusKeyguardTipsViewController.isQsExpand) {
            oplusKeyguardTipsViewController.isQsExpand = false;
            oplusKeyguardTipsViewController.showTips("qsCollapse", true);
        } else {
            if (f <= 0.0f || oplusKeyguardTipsViewController.isQsExpand) {
                return;
            }
            oplusKeyguardTipsViewController.isQsExpand = true;
            oplusKeyguardTipsViewController.hideTips("qsExpand");
        }
    }
}
