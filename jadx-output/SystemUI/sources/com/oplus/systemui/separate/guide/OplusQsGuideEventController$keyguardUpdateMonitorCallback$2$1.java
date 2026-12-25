package com.oplus.systemui.separate.guide;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.plugins.qs.GuideEvent;
import com.oplus.systemui.separate.guide.OplusQsGuideEventController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsGuideEventController$keyguardUpdateMonitorCallback$2$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusQsGuideEventController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardDismissAnimationFinished() {
        OplusQsGuideEventController oplusQsGuideEventController = this.this$0;
        GuideEvent guideEvent = GuideEvent.KEYGUARD_DISMISS;
        OplusQsGuideEventController.Companion companion = OplusQsGuideEventController.Companion;
        oplusQsGuideEventController.notifyGuideEvent(guideEvent);
    }
}
