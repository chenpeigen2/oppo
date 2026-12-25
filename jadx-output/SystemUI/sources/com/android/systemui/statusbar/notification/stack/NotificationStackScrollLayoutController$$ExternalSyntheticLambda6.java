package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.Dumpable;
import com.android.systemui.statusbar.notification.headsup.AnimationStateHandler;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationStackScrollLayoutController$$ExternalSyntheticLambda6 implements NotificationStackScrollLayout.ClearAllAnimationListener, NotificationStackScrollLayout.ClearAllListener, AnimationStateHandler {
    public /* synthetic */ Dumpable f$0;

    @Override // com.android.systemui.statusbar.notification.headsup.AnimationStateHandler
    public void setHeadsUpGoingAwayAnimationsAllowed(boolean z) {
        ((NotificationStackScrollLayout) this.f$0).setHeadsUpGoingAwayAnimationsAllowed(z);
    }
}
