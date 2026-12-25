package com.android.systemui.statusbar.notification.icon.domain.interactor;

import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBypassInteractor;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AlwaysOnDisplayNotificationIconsInteractor {
    private final Flow aodNotifs;

    public AlwaysOnDisplayNotificationIconsInteractor(CoroutineContext coroutineContext, DeviceEntryBypassInteractor deviceEntryBypassInteractor, NotificationIconsInteractor notificationIconsInteractor) {
        this.aodNotifs = FlowKt.flowOn(FlowKt.transformLatest(deviceEntryBypassInteractor.isBypassEnabled(), new AlwaysOnDisplayNotificationIconsInteractor$special$$inlined$flatMapLatest$1(null, notificationIconsInteractor)), coroutineContext);
    }

    public final Flow getAodNotifs() {
        return this.aodNotifs;
    }
}
