package com.android.systemui.statusbar.chips.notification.domain.interactor;

import com.android.systemui.statusbar.chips.notification.domain.interactor.SingleNotificationChipInteractor;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import com.android.systemui.util.time.SystemClockImpl;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StatusBarNotificationChipsInteractor$start$1$1$2$interactor$1 implements Function {
    public /* synthetic */ ActiveNotificationModel $notif;
    public /* synthetic */ StatusBarNotificationChipsInteractor this$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        SingleNotificationChipInteractor.Factory factory = this.this$0.singleNotificationChipInteractorFactory;
        ActiveNotificationModel activeNotificationModel = this.$notif;
        ((SystemClockImpl) this.this$0.systemClock).getClass();
        return factory.create(activeNotificationModel, System.currentTimeMillis());
    }
}
