package com.android.systemui.statusbar.notification.domain.interactor;

import android.util.IndentingPrintWriter;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationListRepository;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SeenNotificationsInteractor {
    private final CoroutineDispatcher bgDispatcher;
    private final StateFlow hasFilteredOutSeenNotifications;
    private final ActiveNotificationListRepository notificationListRepository;
    private final SecureSettings secureSettings;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.domain.interactor.SeenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Unit unit = Unit.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(unit, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.domain.interactor.SeenNotificationsInteractor$isLockScreenShowOnlyUnseenNotificationsEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C16411 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C16411 c16411 = new C16411(2, continuation);
            c16411.L$0 = obj;
            return c16411;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16411) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Unit unit = Unit.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(unit, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public SeenNotificationsInteractor(CoroutineDispatcher coroutineDispatcher, ActiveNotificationListRepository activeNotificationListRepository, SecureSettings secureSettings) {
        this.bgDispatcher = coroutineDispatcher;
        this.notificationListRepository = activeNotificationListRepository;
        this.secureSettings = secureSettings;
        this.hasFilteredOutSeenNotifications = activeNotificationListRepository.getHasFilteredOutSeenNotifications();
    }

    public final void dump(IndentingPrintWriter indentingPrintWriter) {
        indentingPrintWriter.append("SeenNotificationsInteractor").println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        indentingPrintWriter.increaseIndent();
        try {
            indentingPrintWriter.print("hasFilteredOutSeenNotifications", this.notificationListRepository.getHasFilteredOutSeenNotifications().getValue());
            indentingPrintWriter.print("topOngoingNotificationKey", this.notificationListRepository.getTopOngoingNotificationKey().getValue());
            indentingPrintWriter.print("topUnseenNotificationKey", this.notificationListRepository.getTopUnseenNotificationKey().getValue());
        } finally {
            indentingPrintWriter.decreaseIndent();
        }
    }

    public final StateFlow getHasFilteredOutSeenNotifications() {
        return this.hasFilteredOutSeenNotifications;
    }

    public final Flow isLockScreenNotificationMinimalismEnabled() {
        Flow flowOnStart = FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(this.secureSettings, -1, "lock_screen_notification_minimalism"), new AnonymousClass1(2, null));
        SeenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1 seenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1 = new SeenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1(0);
        seenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        seenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.conflate(FlowKt.flowOn(FlowKt.distinctUntilChanged(seenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1), this.bgDispatcher));
    }

    public final Flow isLockScreenShowOnlyUnseenNotificationsEnabled() {
        Flow flowOnStart = FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(this.secureSettings, -1, "lock_screen_show_only_unseen_notifications"), new C16411(2, null));
        SeenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1 seenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1 = new SeenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1(1);
        seenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        seenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.conflate(FlowKt.flowOn(FlowKt.distinctUntilChanged(seenNotificationsInteractor$isLockScreenNotificationMinimalismEnabled$$inlined$map$1), this.bgDispatcher));
    }

    public final boolean isTopOngoingNotification(NotificationEntry notificationEntry) {
        return notificationEntry != null && Intrinsics.areEqual(this.notificationListRepository.getTopOngoingNotificationKey().getValue(), notificationEntry.getKey());
    }

    public final boolean isTopUnseenNotification(NotificationEntry notificationEntry) {
        return notificationEntry != null && Intrinsics.areEqual(this.notificationListRepository.getTopUnseenNotificationKey().getValue(), notificationEntry.getKey());
    }

    public final void setHasFilteredOutSeenNotifications(boolean z) {
        this.notificationListRepository.getHasFilteredOutSeenNotifications().setValue(Boolean.valueOf(z));
    }

    public final void setTopOngoingNotification(NotificationEntry notificationEntry) {
        this.notificationListRepository.getTopOngoingNotificationKey().setValue(notificationEntry != null ? notificationEntry.getKey() : null);
    }

    public final void setTopUnseenNotification(NotificationEntry notificationEntry) {
        this.notificationListRepository.getTopUnseenNotificationKey().setValue(notificationEntry != null ? notificationEntry.getKey() : null);
    }
}
