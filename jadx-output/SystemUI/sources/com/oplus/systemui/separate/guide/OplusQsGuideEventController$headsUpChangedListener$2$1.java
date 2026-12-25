package com.oplus.systemui.separate.guide;

import com.android.systemui.plugins.qs.GuideEvent;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener;
import com.oplus.systemui.separate.guide.OplusQsGuideEventController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsGuideEventController$headsUpChangedListener$2$1 implements OnHeadsUpChangedListener {
    public /* synthetic */ OplusQsGuideEventController this$0;

    @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
    public final void onHeadsUpPinnedModeChanged(boolean z) {
        OplusQsGuideEventController oplusQsGuideEventController = this.this$0;
        GuideEvent guideEvent = z ? GuideEvent.HEADS_UP_NOTIFICATION_SHOW : GuideEvent.HEADS_UP_NOTIFICATION_DISMISS;
        OplusQsGuideEventController.Companion companion = OplusQsGuideEventController.Companion;
        oplusQsGuideEventController.notifyGuideEvent(guideEvent);
    }
}
