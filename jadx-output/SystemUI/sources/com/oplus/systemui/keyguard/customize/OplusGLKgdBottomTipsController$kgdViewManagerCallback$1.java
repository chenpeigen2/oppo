package com.oplus.systemui.keyguard.customize;

import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusGLKgdBottomTipsController$kgdViewManagerCallback$1 implements StatusBarKeyguardViewManager.KeyguardViewManagerCallback {
    public /* synthetic */ OplusGLKgdBottomTipsController this$0;

    @Override // com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager.KeyguardViewManagerCallback
    public final void onQSExpansionChanged(float f) {
        OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController = this.this$0;
        if (f > 0.0f && !oplusGLKgdBottomTipsController.isQsExpand) {
            oplusGLKgdBottomTipsController.isQsExpand = true;
            oplusGLKgdBottomTipsController.hidePermanentDisplay("qsExpand");
        } else {
            if (f > 0.0f || !oplusGLKgdBottomTipsController.isQsExpand) {
                return;
            }
            oplusGLKgdBottomTipsController.isQsExpand = false;
            OplusGLKgdBottomTipsController.refreshPermanentDisplay$default(oplusGLKgdBottomTipsController, "qsCollapse", 6);
        }
    }
}
