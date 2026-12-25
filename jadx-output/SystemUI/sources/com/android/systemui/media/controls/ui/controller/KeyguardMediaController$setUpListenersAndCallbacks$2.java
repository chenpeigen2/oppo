package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.plugins.statusbar.StatusBarStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardMediaController$setUpListenersAndCallbacks$2 implements StatusBarStateController.StateListener {
    public /* synthetic */ KeyguardMediaController this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozingChanged(boolean z) {
        this.this$0.refreshMediaPosition("StatusBarState.onDozingChanged");
    }
}
