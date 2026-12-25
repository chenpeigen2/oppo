package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.wrapper.BundleHeaderViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationChildrenContainer$$ExternalSyntheticLambda0 implements NotificationHeaderViewWrapper.RoundnessChangedListener, BundleHeaderViewWrapper.RoundnessChangedListener {
    public /* synthetic */ NotificationChildrenContainer f$0;

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper.RoundnessChangedListener
    public void applyRoundnessAndInvalidate() {
        this.f$0.invalidate();
    }
}
