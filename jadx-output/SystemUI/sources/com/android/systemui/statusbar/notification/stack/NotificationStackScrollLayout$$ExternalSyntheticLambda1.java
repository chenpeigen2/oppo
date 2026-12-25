package com.android.systemui.statusbar.notification.stack;

import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationStackScrollLayout$$ExternalSyntheticLambda1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ NotificationStackScrollLayout f$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        NotificationStackScrollLayout notificationStackScrollLayout = this.f$0;
        int i = NotificationStackScrollLayout.$r8$clinit;
        notificationStackScrollLayout.updateViewShadows();
        return true;
    }
}
