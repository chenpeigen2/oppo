package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view;

import android.widget.PopupWindow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QuickLaunchToolTips$showRunnable$1$run$2$2 implements PopupWindow.OnDismissListener {
    public /* synthetic */ QuickLaunchToolTips this$0;

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.this$0.getParent().removeView(this.this$0);
    }
}
