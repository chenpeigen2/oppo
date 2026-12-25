package com.android.systemui.statusbar.notification.domain.interactor;

import com.android.systemui.statusbar.notification.data.model.NotifStats;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationListRepository;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import com.android.systemui.statusbar.notification.shared.CallType;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ActiveNotificationsInteractor {
    public static final Companion Companion = new Companion();
    private final Flow activeNotificationRanks;
    private final Flow allNotificationsCount;
    private final Flow allRepresentativeNotifications;
    private final Flow areAnyNotificationsPresent;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Flow hasClearableAlertingNotifications;
    private final Flow hasClearableNotifications;
    private final Flow hasNonClearableSilentNotifications;
    private final Flow ongoingCallNotification;
    private final Flow promotedOngoingNotifications;
    private final ActiveNotificationListRepository repository;
    private final Flow topLevelRepresentativeNotifications;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final boolean isOngoingCallNotification(ActiveNotificationModel activeNotificationModel) {
            return activeNotificationModel.getCallType() == CallType.Ongoing;
        }
    }

    public ActiveNotificationsInteractor(ActiveNotificationListRepository activeNotificationListRepository, CoroutineDispatcher coroutineDispatcher) {
        this.repository = activeNotificationListRepository;
        this.backgroundDispatcher = coroutineDispatcher;
        MutableStateFlow activeNotifications = activeNotificationListRepository.getActiveNotifications();
        ActiveNotificationsInteractor$special$$inlined$map$1 activeNotificationsInteractor$special$$inlined$map$1 = new ActiveNotificationsInteractor$special$$inlined$map$1();
        activeNotificationsInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = activeNotifications;
        activeNotificationsInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowFlowOn = FlowKt.flowOn(activeNotificationsInteractor$special$$inlined$map$1, coroutineDispatcher);
        this.topLevelRepresentativeNotifications = flowFlowOn;
        MutableStateFlow activeNotifications2 = activeNotificationListRepository.getActiveNotifications();
        int i = 0;
        ActiveNotificationsInteractor$special$$inlined$map$2 activeNotificationsInteractor$special$$inlined$map$2 = new ActiveNotificationsInteractor$special$$inlined$map$2(i);
        activeNotificationsInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = activeNotifications2;
        VarHandle.storeStoreFence();
        this.allRepresentativeNotifications = activeNotificationsInteractor$special$$inlined$map$2;
        MutableStateFlow activeNotifications3 = activeNotificationListRepository.getActiveNotifications();
        ActiveNotificationsInteractor$special$$inlined$map$2 activeNotificationsInteractor$special$$inlined$map$22 = new ActiveNotificationsInteractor$special$$inlined$map$2(2);
        activeNotificationsInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = activeNotifications3;
        VarHandle.storeStoreFence();
        this.allNotificationsCount = activeNotificationsInteractor$special$$inlined$map$22;
        ActiveNotificationsInteractor$special$$inlined$map$4 activeNotificationsInteractor$special$$inlined$map$4 = new ActiveNotificationsInteractor$special$$inlined$map$4(i);
        activeNotificationsInteractor$special$$inlined$map$4.$this_unsafeTransform$inlined = flowFlowOn;
        VarHandle.storeStoreFence();
        this.promotedOngoingNotifications = FlowKt.flowOn(FlowKt.distinctUntilChanged(activeNotificationsInteractor$special$$inlined$map$4), coroutineDispatcher);
        int i2 = 1;
        ActiveNotificationsInteractor$special$$inlined$map$4 activeNotificationsInteractor$special$$inlined$map$42 = new ActiveNotificationsInteractor$special$$inlined$map$4(i2);
        activeNotificationsInteractor$special$$inlined$map$42.$this_unsafeTransform$inlined = activeNotificationsInteractor$special$$inlined$map$2;
        VarHandle.storeStoreFence();
        this.ongoingCallNotification = FlowKt.flowOn(FlowKt.distinctUntilChanged(activeNotificationsInteractor$special$$inlined$map$42), coroutineDispatcher);
        MutableStateFlow activeNotifications4 = activeNotificationListRepository.getActiveNotifications();
        ActiveNotificationsInteractor$special$$inlined$map$2 activeNotificationsInteractor$special$$inlined$map$23 = new ActiveNotificationsInteractor$special$$inlined$map$2(3);
        activeNotificationsInteractor$special$$inlined$map$23.$this_unsafeTransform$inlined = activeNotifications4;
        VarHandle.storeStoreFence();
        this.areAnyNotificationsPresent = FlowKt.flowOn(FlowKt.distinctUntilChanged(activeNotificationsInteractor$special$$inlined$map$23), coroutineDispatcher);
        MutableStateFlow activeNotifications5 = activeNotificationListRepository.getActiveNotifications();
        ActiveNotificationsInteractor$special$$inlined$map$2 activeNotificationsInteractor$special$$inlined$map$24 = new ActiveNotificationsInteractor$special$$inlined$map$2(4);
        activeNotificationsInteractor$special$$inlined$map$24.$this_unsafeTransform$inlined = activeNotifications5;
        VarHandle.storeStoreFence();
        this.activeNotificationRanks = activeNotificationsInteractor$special$$inlined$map$24;
        MutableStateFlow notifStats = activeNotificationListRepository.getNotifStats();
        ActiveNotificationsInteractor$special$$inlined$map$2 activeNotificationsInteractor$special$$inlined$map$25 = new ActiveNotificationsInteractor$special$$inlined$map$2(5);
        activeNotificationsInteractor$special$$inlined$map$25.$this_unsafeTransform$inlined = notifStats;
        VarHandle.storeStoreFence();
        this.hasClearableNotifications = FlowKt.flowOn(FlowKt.distinctUntilChanged(activeNotificationsInteractor$special$$inlined$map$25), coroutineDispatcher);
        MutableStateFlow notifStats2 = activeNotificationListRepository.getNotifStats();
        ActiveNotificationsInteractor$special$$inlined$map$2 activeNotificationsInteractor$special$$inlined$map$26 = new ActiveNotificationsInteractor$special$$inlined$map$2(6);
        activeNotificationsInteractor$special$$inlined$map$26.$this_unsafeTransform$inlined = notifStats2;
        VarHandle.storeStoreFence();
        this.hasClearableAlertingNotifications = FlowKt.flowOn(FlowKt.distinctUntilChanged(activeNotificationsInteractor$special$$inlined$map$26), coroutineDispatcher);
        MutableStateFlow notifStats3 = activeNotificationListRepository.getNotifStats();
        ActiveNotificationsInteractor$special$$inlined$map$2 activeNotificationsInteractor$special$$inlined$map$27 = new ActiveNotificationsInteractor$special$$inlined$map$2(i2);
        activeNotificationsInteractor$special$$inlined$map$27.$this_unsafeTransform$inlined = notifStats3;
        VarHandle.storeStoreFence();
        this.hasNonClearableSilentNotifications = FlowKt.flowOn(FlowKt.distinctUntilChanged(activeNotificationsInteractor$special$$inlined$map$27), coroutineDispatcher);
    }

    public final Map<String, ActiveNotificationModel> currentRepresentativeNotifications() {
        return ((ActiveNotificationsStore) this.repository.getActiveNotifications().getValue()).getIndividuals();
    }

    public final Flow getActiveNotificationRanks() {
        return this.activeNotificationRanks;
    }

    public final Flow getAllNotificationsCount() {
        return this.allNotificationsCount;
    }

    public final int getAllNotificationsCountValue() {
        return ((ActiveNotificationsStore) this.repository.getActiveNotifications().getValue()).getIndividuals().size();
    }

    public final Flow getAllRepresentativeNotifications() {
        return this.allRepresentativeNotifications;
    }

    public final Flow getAreAnyNotificationsPresent() {
        return this.areAnyNotificationsPresent;
    }

    public final boolean getAreAnyNotificationsPresentValue() {
        return !((ActiveNotificationsStore) this.repository.getActiveNotifications().getValue()).getRenderList().isEmpty();
    }

    public final Flow getHasClearableAlertingNotifications() {
        return this.hasClearableAlertingNotifications;
    }

    public final Flow getHasClearableNotifications() {
        return this.hasClearableNotifications;
    }

    public final Flow getHasNonClearableSilentNotifications() {
        return this.hasNonClearableSilentNotifications;
    }

    public final Flow getOngoingCallNotification() {
        return this.ongoingCallNotification;
    }

    public final Flow getPromotedOngoingNotifications() {
        return this.promotedOngoingNotifications;
    }

    public final Flow getTopLevelRepresentativeNotifications() {
        return this.topLevelRepresentativeNotifications;
    }

    public final void setNotifStats(NotifStats notifStats) {
        this.repository.getNotifStats().setValue(notifStats);
    }
}
