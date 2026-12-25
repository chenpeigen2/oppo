package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaViewController$screenObserver$1 implements ScreenLifecycle.Observer {
    public /* synthetic */ MediaViewController this$0;

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOff() {
        OplusNotificationLogger.logMediaPanel("MediaViewController", "onScreenTurnedOff");
        this.this$0.seekBarViewModel.checkIfPollingNeeded(true);
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOn() {
        OplusNotificationLogger.logMediaPanel("MediaViewController", "onScreenTurnedOn");
        this.this$0.seekBarViewModel.checkIfPollingNeeded(true);
    }
}
