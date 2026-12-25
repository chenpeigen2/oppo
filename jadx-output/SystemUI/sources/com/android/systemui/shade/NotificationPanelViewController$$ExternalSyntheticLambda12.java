package com.android.systemui.shade;

import com.android.systemui.statusbar.notification.DynamicPrivacyController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda12 implements DynamicPrivacyController.Listener {
    public /* synthetic */ NotificationPanelViewController f$0;

    @Override // com.android.systemui.statusbar.notification.DynamicPrivacyController.Listener
    public final void onDynamicPrivacyChanged() {
        this.f$0.mAnimateNextPositionUpdate = true;
    }
}
