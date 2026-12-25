package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.Dumpable;
import com.android.systemui.statusbar.phone.KeyguardBypassController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationStackScrollLayoutController$$ExternalSyntheticLambda9 implements KeyguardBypassController.OnBypassStateChangedListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Dumpable f$0;

    public /* synthetic */ NotificationStackScrollLayoutController$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.statusbar.phone.KeyguardBypassController.OnBypassStateChangedListener
    public final void onBypassStateChanged(boolean z) {
        int i = this.$r8$classId;
        Dumpable dumpable = this.f$0;
        switch (i) {
            case 0:
                ((NotificationStackScrollLayoutController) dumpable).mNotificationRoundnessManager.setShouldRoundPulsingViews(!z);
                break;
            default:
                ((NotificationStackScrollLayout) dumpable).setKeyguardBypassEnabled(z);
                break;
        }
    }
}
