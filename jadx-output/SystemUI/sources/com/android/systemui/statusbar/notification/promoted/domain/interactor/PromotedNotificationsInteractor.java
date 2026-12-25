package com.android.systemui.statusbar.notification.promoted.domain.interactor;

import com.android.systemui.statusbar.chips.call.domain.interactor.CallChipInteractor;
import com.android.systemui.statusbar.chips.mediaprojection.domain.interactor.MediaProjectionChipInteractor;
import com.android.systemui.statusbar.chips.notification.domain.interactor.StatusBarNotificationChipsInteractor;
import com.android.systemui.statusbar.chips.screenrecord.domain.interactor.ScreenRecordChipInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PromotedNotificationsInteractor {
    private final ActiveNotificationsInteractor activeNotificationsInteractor;
    private final Flow aodPromotedNotification;
    private final Flow callNotification;
    private final Flow mediaProjectionChipNotification;
    private final Flow orderedChipNotificationKeys;
    private final Flow orderedChipNotifications;
    private final Flow promotedChipNotifications;
    private final Flow screenRecordChipNotification;
    private final Flow topPromotedChipNotification;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NotifAndPromotedContent {
        private final String key;
        private final PromotedNotificationContentModels promotedContent;

        public NotifAndPromotedContent(String str, PromotedNotificationContentModels promotedNotificationContentModels) {
            this.key = str;
            this.promotedContent = promotedNotificationContentModels;
        }

        public final String component1() {
            return this.key;
        }

        public final PromotedNotificationContentModels component2() {
            return this.promotedContent;
        }

        public final NotifAndPromotedContent copy(String str, PromotedNotificationContentModels promotedNotificationContentModels) {
            return new NotifAndPromotedContent(str, promotedNotificationContentModels);
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof NotifAndPromotedContent)) {
                return false;
            }
            NotifAndPromotedContent notifAndPromotedContent = (NotifAndPromotedContent) obj;
            return Intrinsics.areEqual(this.key, notifAndPromotedContent.key) && this.promotedContent == notifAndPromotedContent.promotedContent;
        }

        public final String getKey() {
            return this.key;
        }

        public final PromotedNotificationContentModels getPromotedContent() {
            return this.promotedContent;
        }

        public final int hashCode() {
            String key;
            int iHashCode = this.key.hashCode() * 31;
            PromotedNotificationContentModels promotedNotificationContentModels = this.promotedContent;
            return iHashCode + ((promotedNotificationContentModels == null || (key = promotedNotificationContentModels.getKey()) == null) ? 0 : key.hashCode());
        }

        public String toString() {
            return "NotifAndPromotedContent(key=" + this.key + ", promotedContent=" + this.promotedContent + ")";
        }
    }

    public PromotedNotificationsInteractor(ActiveNotificationsInteractor activeNotificationsInteractor, ScreenRecordChipInteractor screenRecordChipInteractor, MediaProjectionChipInteractor mediaProjectionChipInteractor, CallChipInteractor callChipInteractor, StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor, CoroutineDispatcher coroutineDispatcher) {
        this.activeNotificationsInteractor = activeNotificationsInteractor;
        Flow flowTransformLatest = FlowKt.transformLatest(screenRecordChipInteractor.getScreenRecordState(), new PromotedNotificationsInteractor$special$$inlined$flatMapLatest$1(this, null));
        this.screenRecordChipNotification = flowTransformLatest;
        Flow flowTransformLatest2 = FlowKt.transformLatest(mediaProjectionChipInteractor.getProjection(), new PromotedNotificationsInteractor$special$$inlined$flatMapLatest$2(this, null));
        this.mediaProjectionChipNotification = flowTransformLatest2;
        StateFlow ongoingCallState = callChipInteractor.getOngoingCallState();
        PromotedNotificationsInteractor$special$$inlined$map$2 promotedNotificationsInteractor$special$$inlined$map$2 = new PromotedNotificationsInteractor$special$$inlined$map$2(3);
        promotedNotificationsInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = ongoingCallState;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(promotedNotificationsInteractor$special$$inlined$map$2);
        this.callNotification = flowDistinctUntilChanged;
        Flow allNotificationChips = statusBarNotificationChipsInteractor.getAllNotificationChips();
        PromotedNotificationsInteractor$special$$inlined$map$2 promotedNotificationsInteractor$special$$inlined$map$22 = new PromotedNotificationsInteractor$special$$inlined$map$2(0);
        promotedNotificationsInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = allNotificationChips;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(promotedNotificationsInteractor$special$$inlined$map$22);
        this.promotedChipNotifications = flowDistinctUntilChanged2;
        Flow flowCombine = FlowKt.combine(flowTransformLatest, flowTransformLatest2, flowDistinctUntilChanged, flowDistinctUntilChanged2, new PromotedNotificationsInteractor$orderedChipNotifications$1(5, null));
        this.orderedChipNotifications = flowCombine;
        PromotedNotificationsInteractor$special$$inlined$map$2 promotedNotificationsInteractor$special$$inlined$map$23 = new PromotedNotificationsInteractor$special$$inlined$map$2(1);
        promotedNotificationsInteractor$special$$inlined$map$23.$this_unsafeTransform$inlined = flowCombine;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged3 = FlowKt.distinctUntilChanged(promotedNotificationsInteractor$special$$inlined$map$23, new PromotedNotificationsInteractor$$ExternalSyntheticLambda0());
        this.topPromotedChipNotification = flowDistinctUntilChanged3;
        this.aodPromotedNotification = FlowKt.distinctUntilChanged(FlowKt.combine(flowDistinctUntilChanged3, activeNotificationsInteractor.getTopLevelRepresentativeNotifications(), new PromotedNotificationsInteractor$aodPromotedNotification$1(this, null)), new PromotedNotificationsInteractor$$ExternalSyntheticLambda0());
        PromotedNotificationsInteractor$special$$inlined$map$2 promotedNotificationsInteractor$special$$inlined$map$24 = new PromotedNotificationsInteractor$special$$inlined$map$2(2);
        promotedNotificationsInteractor$special$$inlined$map$24.$this_unsafeTransform$inlined = flowCombine;
        VarHandle.storeStoreFence();
        this.orderedChipNotificationKeys = FlowKt.flowOn(FlowKt.distinctUntilChanged(promotedNotificationsInteractor$special$$inlined$map$24), coroutineDispatcher);
    }

    public static final Flow access$createRecordingNotificationFlow(PromotedNotificationsInteractor promotedNotificationsInteractor, String str) {
        if (str == null) {
            promotedNotificationsInteractor.getClass();
            return FlowKt.flowOf((Object) null);
        }
        Flow allRepresentativeNotifications = promotedNotificationsInteractor.activeNotificationsInteractor.getAllRepresentativeNotifications();
        PromotedNotificationsInteractor$createRecordingNotificationFlow$$inlined$map$1 promotedNotificationsInteractor$createRecordingNotificationFlow$$inlined$map$1 = new PromotedNotificationsInteractor$createRecordingNotificationFlow$$inlined$map$1();
        promotedNotificationsInteractor$createRecordingNotificationFlow$$inlined$map$1.$this_unsafeTransform$inlined = allRepresentativeNotifications;
        promotedNotificationsInteractor$createRecordingNotificationFlow$$inlined$map$1.this$0 = promotedNotificationsInteractor;
        promotedNotificationsInteractor$createRecordingNotificationFlow$$inlined$map$1.$hostPackage$inlined = str;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(promotedNotificationsInteractor$createRecordingNotificationFlow$$inlined$map$1);
    }

    public final Flow getAodPromotedNotification() {
        return this.aodPromotedNotification;
    }

    public final Flow getOrderedChipNotificationKeys() {
        return this.orderedChipNotificationKeys;
    }
}
