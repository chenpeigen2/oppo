package com.android.settingslib.notification.domain.interactor;

import com.android.settingslib.notification.data.repository.ZenModeRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationsSoundPolicyInteractor {
    private final Flow areAlarmsAllowed;
    private final Flow isMediaAllowed;
    private final Flow isRingerAllowed;
    private final Flow isSystemAllowed;
    private final ZenModeRepository repository;

    public NotificationsSoundPolicyInteractor(ZenModeRepository zenModeRepository) {
        this.repository = zenModeRepository;
        StateFlow notificationPolicy = getNotificationPolicy();
        NotificationsSoundPolicyInteractor$special$$inlined$map$1 notificationsSoundPolicyInteractor$special$$inlined$map$1 = new NotificationsSoundPolicyInteractor$special$$inlined$map$1(0);
        notificationsSoundPolicyInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = notificationPolicy;
        VarHandle.storeStoreFence();
        this.areAlarmsAllowed = notificationsSoundPolicyInteractor$special$$inlined$map$1;
        StateFlow notificationPolicy2 = getNotificationPolicy();
        NotificationsSoundPolicyInteractor$special$$inlined$map$1 notificationsSoundPolicyInteractor$special$$inlined$map$12 = new NotificationsSoundPolicyInteractor$special$$inlined$map$1(1);
        notificationsSoundPolicyInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = notificationPolicy2;
        VarHandle.storeStoreFence();
        this.isMediaAllowed = notificationsSoundPolicyInteractor$special$$inlined$map$12;
        StateFlow notificationPolicy3 = getNotificationPolicy();
        NotificationsSoundPolicyInteractor$special$$inlined$map$1 notificationsSoundPolicyInteractor$special$$inlined$map$13 = new NotificationsSoundPolicyInteractor$special$$inlined$map$1(2);
        notificationsSoundPolicyInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = notificationPolicy3;
        VarHandle.storeStoreFence();
        this.isSystemAllowed = notificationsSoundPolicyInteractor$special$$inlined$map$13;
        StateFlow notificationPolicy4 = getNotificationPolicy();
        NotificationsSoundPolicyInteractor$special$$inlined$map$1 notificationsSoundPolicyInteractor$special$$inlined$map$14 = new NotificationsSoundPolicyInteractor$special$$inlined$map$1(3);
        notificationsSoundPolicyInteractor$special$$inlined$map$14.$this_unsafeTransform$inlined = notificationPolicy4;
        VarHandle.storeStoreFence();
        this.isRingerAllowed = notificationsSoundPolicyInteractor$special$$inlined$map$14;
    }

    private final StateFlow getNotificationPolicy() {
        return this.repository.getConsolidatedNotificationPolicy();
    }

    public final Flow getAreAlarmsAllowed() {
        return this.areAlarmsAllowed;
    }

    public final StateFlow getZenMode() {
        return this.repository.getGlobalZenMode();
    }

    public final Flow isMediaAllowed() {
        return this.isMediaAllowed;
    }

    public final Flow isRingerAllowed() {
        return this.isRingerAllowed;
    }

    public final Flow isSystemAllowed() {
        return this.isSystemAllowed;
    }

    /* renamed from: isZenMuted-tLTdkI8, reason: not valid java name */
    public final Flow m5375isZenMutedtLTdkI8(int i) {
        return FlowKt.combine(FlowKt.filterNotNull(getZenMode()), FlowKt.filterNotNull(this.areAlarmsAllowed), FlowKt.filterNotNull(this.isMediaAllowed), FlowKt.filterNotNull(this.isRingerAllowed), FlowKt.filterNotNull(this.isSystemAllowed), new NotificationsSoundPolicyInteractor$isZenMuted$1(i, null));
    }
}
