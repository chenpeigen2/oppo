package com.oplus.systemui.notification.row.menupanel.session.policies;

import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuGateResult;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionContext;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WindowInsetOverlayMenuPolicy implements OverlayMenuPolicy {
    private final String id = "window_inset";
    public boolean listening;
    private OverlayMenuInterruptSink sink;

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public boolean appliesTo(OverlayMenuSessionContext overlayMenuSessionContext) {
        return true;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public OverlayMenuGateResult canAllowShow(OverlayMenuSessionContext overlayMenuSessionContext) {
        int[] iArr = new int[2];
        overlayMenuSessionContext.getOriginView().getLocationInWindow(iArr);
        return (iArr[0] == 0 && iArr[1] == 0) ? new OverlayMenuGateResult.Deny(getId()) : OverlayMenuGateResult.Allow.INSTANCE;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public String getId() {
        return this.id;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public void startWatching(OverlayMenuSessionContext overlayMenuSessionContext, OverlayMenuInterruptSink overlayMenuInterruptSink) {
        this.sink = overlayMenuInterruptSink;
        if (this.listening) {
            return;
        }
        NotificationStackScrollLayoutExt notificationStackScrollLayoutExt = (NotificationStackScrollLayoutExt) DependencyEx.sDependency.getDependency(NotificationStackScrollLayoutExt.class);
        if (notificationStackScrollLayoutExt != null) {
            WindowInsetOverlayMenuPolicy$$ExternalSyntheticLambda0 windowInsetOverlayMenuPolicy$$ExternalSyntheticLambda0 = new WindowInsetOverlayMenuPolicy$$ExternalSyntheticLambda0();
            windowInsetOverlayMenuPolicy$$ExternalSyntheticLambda0.f$0 = overlayMenuInterruptSink;
            windowInsetOverlayMenuPolicy$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            notificationStackScrollLayoutExt.setWindowInsetChangedListener(windowInsetOverlayMenuPolicy$$ExternalSyntheticLambda0);
        }
        this.listening = true;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public final void stopWatching() {
        if (this.listening) {
            NotificationStackScrollLayoutExt notificationStackScrollLayoutExt = (NotificationStackScrollLayoutExt) DependencyEx.sDependency.getDependency(NotificationStackScrollLayoutExt.class);
            if (notificationStackScrollLayoutExt != null) {
                notificationStackScrollLayoutExt.setWindowInsetChangedListener(null);
            }
            this.sink = null;
            this.listening = false;
        }
    }
}
