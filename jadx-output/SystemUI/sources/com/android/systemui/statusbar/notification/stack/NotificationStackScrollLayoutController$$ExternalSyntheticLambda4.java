package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.media.controls.ui.controller.KeyguardMediaController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationStackScrollLayoutController$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ NotificationStackScrollLayoutController f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.f$0;
        KeyguardMediaController keyguardMediaController = notificationStackScrollLayoutController.mKeyguardMediaController;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
        if (zBooleanValue) {
            notificationStackScrollLayout.generateAddAnimation(keyguardMediaController.getSinglePaneContainer());
        } else {
            notificationStackScrollLayout.generateRemoveAnimation(keyguardMediaController.getSinglePaneContainer());
        }
        notificationStackScrollLayout.requestChildrenUpdate$1();
        return Unit.INSTANCE;
    }
}
