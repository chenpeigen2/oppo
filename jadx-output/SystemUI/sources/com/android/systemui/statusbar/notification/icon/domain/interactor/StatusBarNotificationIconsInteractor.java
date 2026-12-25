package com.android.systemui.statusbar.notification.icon.domain.interactor;

import com.android.systemui.statusbar.data.repository.NotificationListenerSettingsRepository;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StatusBarNotificationIconsInteractor {
    private final Flow hasStatusBarNotifications;
    private final Flow statusBarNotifs;

    public StatusBarNotificationIconsInteractor(CoroutineContext coroutineContext, NotificationIconsInteractor notificationIconsInteractor, NotificationListenerSettingsRepository notificationListenerSettingsRepository) {
        Flow flowFlowOn = FlowKt.flowOn(FlowKt.transformLatest(notificationListenerSettingsRepository.getShowSilentStatusIcons(), new StatusBarNotificationIconsInteractor$special$$inlined$flatMapLatest$1(null, notificationIconsInteractor)), coroutineContext);
        this.statusBarNotifs = flowFlowOn;
        StatusBarNotificationIconsInteractor$special$$inlined$map$1 statusBarNotificationIconsInteractor$special$$inlined$map$1 = new StatusBarNotificationIconsInteractor$special$$inlined$map$1();
        statusBarNotificationIconsInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFlowOn;
        VarHandle.storeStoreFence();
        this.hasStatusBarNotifications = FlowKt.flowOn(statusBarNotificationIconsInteractor$special$$inlined$map$1, coroutineContext);
    }

    public static /* synthetic */ void getStatusBarNotifs$annotations() {
    }

    public final Flow getHasStatusBarNotifications() {
        return this.hasStatusBarNotifications;
    }

    public final Flow getStatusBarNotifs() {
        return this.statusBarNotifs;
    }
}
