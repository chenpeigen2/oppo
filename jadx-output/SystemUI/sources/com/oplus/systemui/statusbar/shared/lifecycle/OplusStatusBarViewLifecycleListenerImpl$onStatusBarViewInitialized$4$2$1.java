package com.oplus.systemui.statusbar.shared.lifecycle;

import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.oplus.systemui.statusbar.seeding.ScaleChangedListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusStatusBarViewLifecycleListenerImpl$onStatusBarViewInitialized$4$2$1 implements ScaleChangedListener {
    public /* synthetic */ OplusStatusBarViewLifecycleListenerImpl this$0;

    @Override // com.oplus.systemui.statusbar.seeding.ScaleChangedListener
    public final void onScaleChanged(float f) {
        OplusStatusBarViewLifecycleListenerImpl oplusStatusBarViewLifecycleListenerImpl = this.this$0;
        if (((OplusSeparateNotificationAndQSEx) oplusStatusBarViewLifecycleListenerImpl.separateNotificationAndQSEx.get()).enableSeparateNotificationAndQS()) {
            ((OplusSeparateNotificationAndQSEx) oplusStatusBarViewLifecycleListenerImpl.separateNotificationAndQSEx.get()).onSystemIconScaleChanged(f);
        }
    }
}
