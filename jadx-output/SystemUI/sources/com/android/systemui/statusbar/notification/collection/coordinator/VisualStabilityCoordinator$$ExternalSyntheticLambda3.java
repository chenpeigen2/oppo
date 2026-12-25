package com.android.systemui.statusbar.notification.collection.coordinator;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class VisualStabilityCoordinator$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VisualStabilityCoordinator f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        VisualStabilityCoordinator visualStabilityCoordinator = this.f$0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (i) {
            case 0:
                visualStabilityCoordinator.mNotifPanelCollapsing = zBooleanValue;
                visualStabilityCoordinator.updateAllowedStates("notifPanelCollapsing", zBooleanValue, false);
                break;
            case 1:
                visualStabilityCoordinator.mNotifPanelLaunchingActivity = zBooleanValue;
                visualStabilityCoordinator.updateAllowedStates("notifPanelLaunchingActivity", zBooleanValue, false);
                break;
            default:
                visualStabilityCoordinator.mCommunalShowing = zBooleanValue;
                visualStabilityCoordinator.updateAllowedStates("communalShowing", zBooleanValue, false);
                break;
        }
    }
}
