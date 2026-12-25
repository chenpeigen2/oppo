package com.oplus.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationStackScrollLayoutExtImpl$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ NotificationStackScrollLayoutExtImpl f$0;
    public /* synthetic */ NotificationStackScrollLayout f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NotificationStackScrollLayoutExtImpl notificationStackScrollLayoutExtImpl = this.f$0;
        NotificationStackScrollLayout notificationStackScrollLayout = this.f$1;
        float fFloatValue = ((Float) obj).floatValue();
        NotificationStackScrollLayoutExtImpl.Companion companion = NotificationStackScrollLayoutExtImpl.Companion;
        notificationStackScrollLayoutExtImpl.updatePivot();
        notificationStackScrollLayout.setScaleX(fFloatValue);
        notificationStackScrollLayout.setScaleY(fFloatValue);
        return Unit.INSTANCE;
    }
}
