package com.oplus.systemui.statusbar.phone.dynamic.icon;

import com.oplus.systemui.statusbar.phone.dynamic.icon.OplusStatusBarIconView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusStatusBarIconView$setVisibleState$visibleRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusStatusBarIconView this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OplusStatusBarIconView oplusStatusBarIconView = this.this$0;
                OplusStatusBarIconView.Companion companion = OplusStatusBarIconView.Companion;
                oplusStatusBarIconView.setVisibility(0);
                break;
            default:
                OplusStatusBarIconView oplusStatusBarIconView2 = this.this$0;
                OplusStatusBarIconView.Companion companion2 = OplusStatusBarIconView.Companion;
                oplusStatusBarIconView2.setVisibility(8);
                break;
        }
    }
}
