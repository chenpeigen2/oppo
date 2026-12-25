package com.android.systemui.statusbar.notification.icon.domain.interactor;

import android.content.Context;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationListRepository;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore;
import com.android.systemui.statusbar.notification.data.repository.NotificationsKeyguardViewStateRepository;
import com.android.systemui.statusbar.notification.promoted.domain.interactor.AODPromotedNotificationInteractor;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationEntryModel;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationGroupModel;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import com.android.systemui.statusbar.phone.fragment.CollapsedStatusBarFragmentLogger;
import com.android.wm.shell.bubbles.Bubbles;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.optionals.OptionalsKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationIconsInteractor {
    private final ActiveNotificationListRepository activeNotificationsRepository;
    private final Flow aodPromotedKeyToHide;
    private final Context appContext;
    private final Optional<Bubbles> bubbles;
    private final CollapsedStatusBarFragmentLogger collapsedStatusBarFragmentLogger;
    private final NotificationsKeyguardViewStateRepository keyguardViewStateRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.icon.domain.interactor.NotificationIconsInteractor$filteredNotifSet$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function4 {
        final /* synthetic */ boolean $showAmbient;
        final /* synthetic */ boolean $showDismissed;
        final /* synthetic */ boolean $showLowPriority;
        final /* synthetic */ boolean $showPulsing;
        final /* synthetic */ boolean $showRepliedMessages;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Continuation continuation) {
            super(4, continuation);
            this.$showAmbient = z;
            this.$showLowPriority = z2;
            this.$showDismissed = z3;
            this.$showRepliedMessages = z4;
            this.$showPulsing = z5;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
            AnonymousClass1 anonymousClass1 = NotificationIconsInteractor.this.new AnonymousClass1(this.$showAmbient, this.$showLowPriority, this.$showDismissed, this.$showRepliedMessages, this.$showPulsing, (Continuation) obj4);
            anonymousClass1.L$0 = (ActiveNotificationsStore) obj;
            anonymousClass1.L$1 = (String) obj2;
            anonymousClass1.Z$0 = zBooleanValue;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ActiveNotificationsStore activeNotificationsStore = (ActiveNotificationsStore) this.L$0;
            String str = (String) this.L$1;
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Sequence sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(activeNotificationsStore.getRenderList());
            NotificationIconsInteractor notificationIconsInteractor = NotificationIconsInteractor.this;
            boolean z2 = this.$showAmbient;
            boolean z3 = this.$showLowPriority;
            boolean z4 = this.$showDismissed;
            boolean z5 = this.$showRepliedMessages;
            boolean z6 = this.$showPulsing;
            NotificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0 notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0 = new NotificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0();
            notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$0 = activeNotificationsStore;
            notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$1 = notificationIconsInteractor;
            notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$2 = z2;
            notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$3 = z3;
            notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$4 = z4;
            notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$5 = z5;
            notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$6 = z6;
            notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$7 = str;
            notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$8 = z;
            VarHandle.storeStoreFence();
            return SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.mapNotNull(sequenceAsSequence, notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0));
        }
    }

    public NotificationIconsInteractor(ActiveNotificationListRepository activeNotificationListRepository, Optional<Bubbles> optional, AODPromotedNotificationInteractor aODPromotedNotificationInteractor, NotificationsKeyguardViewStateRepository notificationsKeyguardViewStateRepository, CollapsedStatusBarFragmentLogger collapsedStatusBarFragmentLogger, Context context) {
        this.activeNotificationsRepository = activeNotificationListRepository;
        this.bubbles = optional;
        this.keyguardViewStateRepository = notificationsKeyguardViewStateRepository;
        this.collapsedStatusBarFragmentLogger = collapsedStatusBarFragmentLogger;
        this.appContext = context;
        this.aodPromotedKeyToHide = FlowKt.combine(aODPromotedNotificationInteractor.getContent(), aODPromotedNotificationInteractor.isPresent(), new NotificationIconsInteractor$aodPromotedKeyToHide$1(3, null));
    }

    public static final boolean access$shouldShowNotificationIcon(NotificationIconsInteractor notificationIconsInteractor, ActiveNotificationModel activeNotificationModel, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, boolean z6) {
        notificationIconsInteractor.getClass();
        if (!z && activeNotificationModel.isAmbient) {
            return false;
        }
        if ((!z2 && activeNotificationModel.isOplusNormalSilent) || !activeNotificationModel.getOplusShouldShowIcon()) {
            return false;
        }
        if (!z2 && activeNotificationModel.isSilent) {
            return false;
        }
        if (!z3 && activeNotificationModel.isRowDismissed) {
            return false;
        }
        if (!z4 && activeNotificationModel.isLastMessageFromReply) {
            return false;
        }
        if (!z && activeNotificationModel.isSuppressedFromStatusBar) {
            return false;
        }
        if ((!z5 && activeNotificationModel.isPulsing && !z6) || Intrinsics.areEqual(activeNotificationModel.getKey(), str)) {
            return false;
        }
        Bubbles bubbles = (Bubbles) OptionalsKt.getOrNull(notificationIconsInteractor.bubbles);
        return (bubbles == null || !bubbles.isBubbleExpanded(activeNotificationModel.getKey())) && !activeNotificationModel.isHideStatusBarNotification;
    }

    public static boolean areAllChildrenSuppressed(List list) {
        List<ActiveNotificationEntryModel> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return true;
        }
        for (ActiveNotificationEntryModel activeNotificationEntryModel : list2) {
            if ((activeNotificationEntryModel instanceof ActiveNotificationModel) && !((ActiveNotificationModel) activeNotificationEntryModel).isSuppressedFromStatusBar) {
                return false;
            }
            if ((activeNotificationEntryModel instanceof ActiveNotificationGroupModel) && !areAllChildrenSuppressed(((ActiveNotificationGroupModel) activeNotificationEntryModel).getChildren())) {
                return false;
            }
        }
        return true;
    }

    public final Flow filteredNotifSet(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        return FlowKt.combine(this.activeNotificationsRepository.getActiveNotifications(), z6 ? FlowKt.flowOf((Object) null) : this.aodPromotedKeyToHide, this.keyguardViewStateRepository.getAreNotificationsFullyHidden(), new AnonymousClass1(z, z2, z3, z4, z5, null));
    }
}
