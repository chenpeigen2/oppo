package com.android.systemui.statusbar.notification.stack.ui.view;

import android.service.notification.NotificationListenerService;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.InstanceId;
import com.android.internal.statusbar.IStatusBarService;
import com.android.internal.statusbar.NotificationVisibility;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.logging.NotificationPanelLogger;
import com.android.systemui.statusbar.notification.logging.NotificationPanelLoggerImpl;
import com.android.systemui.statusbar.notification.logging.nano.Notifications$Notification;
import com.android.systemui.statusbar.notification.logging.nano.Notifications$NotificationList;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import com.google.protobuf.nano.MessageNano;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationStatsLoggerImpl implements NotificationStatsLogger {
    private final ActiveNotificationsInteractor activeNotificationsInteractor;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher bgDispatcher;
    private final NotificationListenerService notificationListenerService;
    private final NotificationPanelLogger notificationPanelLogger;
    private final IStatusBarService statusBarService;
    private final Map<String, ExpansionState> expansionStates = new ConcurrentHashMap();
    private final Map<String, Boolean> lastReportedExpansionValues = new ConcurrentHashMap();
    private final Channel visibilityLogger = ChannelKt.Channel$default(2, 4, BufferOverflow.DROP_OLDEST);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationStatsLoggerImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NotificationStatsLoggerImpl notificationStatsLoggerImpl = NotificationStatsLoggerImpl.this;
                this.label = 1;
                if (NotificationStatsLoggerImpl.access$consumeVisibilityActions(notificationStatsLoggerImpl, this) == coroutine_suspended) {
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
    public abstract class VisibilityAction {
        public final int activeCount;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Change extends VisibilityAction {
            public final int activeCount;
            private final Map<String, VisibilityState> visibilities;

            public Change(Map<String, VisibilityState> map, int i) {
                super(i);
                this.visibilities = map;
                this.activeCount = i;
            }

            public final Map<String, VisibilityState> component1() {
                return this.visibilities;
            }

            public final Change copy(Map<String, VisibilityState> map, int i) {
                return new Change(map, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Change)) {
                    return false;
                }
                Change change = (Change) obj;
                return Intrinsics.areEqual(this.visibilities, change.visibilities) && this.activeCount == change.activeCount;
            }

            @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl.VisibilityAction
            public int getActiveCount() {
                return this.activeCount;
            }

            public final Map<String, VisibilityState> getVisibilities() {
                return this.visibilities;
            }

            public final int hashCode() {
                return Integer.hashCode(this.activeCount) + (this.visibilities.hashCode() * 31);
            }

            public String toString() {
                return "Change(visibilities=" + this.visibilities + ", activeCount=" + this.activeCount + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Clear extends VisibilityAction {
            public final int activeCount;

            public Clear(int i) {
                super(i);
                this.activeCount = i;
            }

            public final Clear copy(int i) {
                return new Clear(i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Clear) && this.activeCount == ((Clear) obj).activeCount;
            }

            @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl.VisibilityAction
            public int getActiveCount() {
                return this.activeCount;
            }

            public final int hashCode() {
                return Integer.hashCode(this.activeCount);
            }

            public String toString() {
                return ActionsConstraints$$ExternalSyntheticOutline0.m(this.activeCount, "Clear(activeCount=", ")");
            }
        }

        public VisibilityAction(int i) {
            this.activeCount = i;
        }

        public int getActiveCount() {
            return this.activeCount;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class VisibilityState {
        private final String key;
        public final int location;
        public final int rank;

        public VisibilityState(String str, int i, int i2) {
            this.key = str;
            this.location = i;
            this.rank = i2;
        }

        public final String component1() {
            return this.key;
        }

        public final VisibilityState copy(String str, int i, int i2) {
            return new VisibilityState(str, i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VisibilityState)) {
                return false;
            }
            VisibilityState visibilityState = (VisibilityState) obj;
            return Intrinsics.areEqual(this.key, visibilityState.key) && this.location == visibilityState.location && this.rank == visibilityState.rank;
        }

        public final String getKey() {
            return this.key;
        }

        public final int getLocation() {
            return this.location;
        }

        public final int getRank() {
            return this.rank;
        }

        public final int hashCode() {
            return Integer.hashCode(this.rank) + MonoSpline$$ExternalSyntheticOutline0.m(this.location, this.key.hashCode() * 31, 31);
        }

        public String toString() {
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.rank, ")", ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.location, "VisibilityState(key=", this.key, ", location=", ", rank="));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl$maybeLogVisibilityChanges$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Map<String, VisibilityState> $newlyVisible;
        final /* synthetic */ NotificationVisibility[] $newlyVisibleAr;
        final /* synthetic */ NotificationVisibility[] $noLongerVisibleAr;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(NotificationVisibility[] notificationVisibilityArr, NotificationVisibility[] notificationVisibilityArr2, Map map, Continuation continuation) {
            super(2, continuation);
            this.$newlyVisibleAr = notificationVisibilityArr;
            this.$noLongerVisibleAr = notificationVisibilityArr2;
            this.$newlyVisible = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationStatsLoggerImpl.this.new AnonymousClass3(this.$newlyVisibleAr, this.$noLongerVisibleAr, this.$newlyVisible, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            NotificationStatsLoggerImpl.this.statusBarService.onNotificationVisibilityChanged(this.$newlyVisibleAr, this.$noLongerVisibleAr);
            if (!this.$newlyVisible.isEmpty()) {
                NotificationStatsLoggerImpl.this.notificationListenerService.setNotificationsShown((String[]) this.$newlyVisible.keySet().toArray(new String[0]));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl$onLockscreenOrShadeInteractive$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    final class C16451 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<ActiveNotificationModel> $activeNotifications;
        final /* synthetic */ boolean $isOnLockScreen;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl$onLockscreenOrShadeInteractive$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes2.dex */
        final class C04771 extends SuspendLambda implements Function2 {
            final /* synthetic */ List<ActiveNotificationModel> $activeNotifications;
            final /* synthetic */ boolean $isOnLockScreen;
            int label;
            final /* synthetic */ NotificationStatsLoggerImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04771(NotificationStatsLoggerImpl notificationStatsLoggerImpl, boolean z, List list, Continuation continuation) {
                super(2, continuation);
                this.this$0 = notificationStatsLoggerImpl;
                this.$isOnLockScreen = z;
                this.$activeNotifications = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04771(this.this$0, this.$isOnLockScreen, this.$activeNotifications, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04771) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                NotificationPanelLogger notificationPanelLogger = this.this$0.notificationPanelLogger;
                boolean z = this.$isOnLockScreen;
                List<ActiveNotificationModel> list = this.$activeNotifications;
                Notifications$NotificationList notifications$NotificationList = new Notifications$NotificationList();
                List<ActiveNotificationModel> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (ActiveNotificationModel activeNotificationModel : list2) {
                    Notifications$Notification notifications$Notification = new Notifications$Notification();
                    notifications$Notification.uid = activeNotificationModel.getUid();
                    notifications$Notification.packageName = activeNotificationModel.getPackageName();
                    InstanceId instanceId = activeNotificationModel.getInstanceId();
                    if (instanceId != null) {
                        notifications$Notification.instanceId = instanceId.getId();
                    }
                    notifications$Notification.isGroupSummary = activeNotificationModel.isGroupSummary;
                    notifications$Notification.section = NotificationPanelLogger.toNotificationSection(activeNotificationModel.getBucket());
                    arrayList.add(notifications$Notification);
                }
                Notifications$Notification[] notifications$NotificationArr = (Notifications$Notification[]) arrayList.toArray(new Notifications$Notification[0]);
                if (notifications$NotificationArr.length != 0) {
                    notifications$NotificationList.notifications = notifications$NotificationArr;
                }
                ((NotificationPanelLoggerImpl) notificationPanelLogger).getClass();
                SysUiStatsLog.write((z ? NotificationPanelLogger.NotificationPanelEvent.NOTIFICATION_PANEL_OPEN_LOCKSCREEN : NotificationPanelLogger.NotificationPanelEvent.NOTIFICATION_PANEL_OPEN_STATUS_BAR).getId(), notifications$NotificationList.notifications.length, MessageNano.toByteArray(notifications$NotificationList));
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16451(boolean z, List list, Continuation continuation) {
            super(2, continuation);
            this.$isOnLockScreen = z;
            this.$activeNotifications = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationStatsLoggerImpl.this.new C16451(this.$isOnLockScreen, this.$activeNotifications, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16451) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcher = NotificationStatsLoggerImpl.this.bgDispatcher;
                C04771 c04771 = new C04771(NotificationStatsLoggerImpl.this, this.$isOnLockScreen, this.$activeNotifications, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcher, c04771, this) == coroutine_suspended) {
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

    public NotificationStatsLoggerImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, NotificationListenerService notificationListenerService, NotificationPanelLogger notificationPanelLogger, IStatusBarService iStatusBarService, ActiveNotificationsInteractor activeNotificationsInteractor) {
        this.applicationScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.notificationListenerService = notificationListenerService;
        this.notificationPanelLogger = notificationPanelLogger;
        this.statusBarService = iStatusBarService;
        this.activeNotificationsInteractor = activeNotificationsInteractor;
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(null), 7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0102 A[Catch: all -> 0x0118, TryCatch #2 {all -> 0x0118, blocks: (B:45:0x0186, B:27:0x00c0, B:31:0x00fa, B:33:0x0102, B:35:0x0110, B:41:0x0125, B:38:0x011d, B:40:0x0121, B:46:0x01a9, B:47:0x01ae), top: B:58:0x0186 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /* JADX WARN: Type inference failed for: r10v5, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r22v0, types: [com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v17, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r9v13, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r9v16, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x017a -> B:58:0x0186). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$consumeVisibilityActions(com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl r22, kotlin.coroutines.jvm.internal.ContinuationImpl r23) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl.access$consumeVisibilityActions(com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static /* synthetic */ void getLastReportedExpansionValues$annotations() {
    }

    public static NotificationVisibility[] mapToNotificationVisibilitiesAr(Map map, int i, boolean z) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            VisibilityState visibilityState = (VisibilityState) entry.getValue();
            arrayList.add(NotificationVisibility.obtain(str, visibilityState.getRank(), i, z, NotificationStatsLoggerImplKt.access$toNotificationLocation(visibilityState.getLocation())));
        }
        return (NotificationVisibility[]) arrayList.toArray(new NotificationVisibility[0]);
    }

    public final Map<String, Boolean> getLastReportedExpansionValues() {
        return this.lastReportedExpansionValues;
    }

    public final void maybeLogNotificationExpansionChange(ExpansionState expansionState) {
        boolean visible = expansionState.getVisible();
        boolean z = expansionState.isExpanded;
        if (visible) {
            Boolean bool = this.lastReportedExpansionValues.get(expansionState.getKey());
            if (bool != null || z) {
                if (bool == null || !bool.equals(Boolean.valueOf(z))) {
                    CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new NotificationStatsLoggerImpl$logNotificationExpansionChange$1(this, expansionState, null), 7);
                    this.lastReportedExpansionValues.put(expansionState.getKey(), Boolean.valueOf(z));
                }
            }
        }
    }

    public final Object maybeLogVisibilityChanges(Map map, Map map2, int i, Continuation continuation) {
        if (map.isEmpty() && map2.isEmpty()) {
            return Unit.INSTANCE;
        }
        NotificationVisibility[] notificationVisibilityArrMapToNotificationVisibilitiesAr = mapToNotificationVisibilitiesAr(map, i, true);
        NotificationVisibility[] notificationVisibilityArrMapToNotificationVisibilitiesAr2 = mapToNotificationVisibilitiesAr(map2, i, false);
        if (notificationVisibilityArrMapToNotificationVisibilitiesAr.length != 0) {
            for (ActiveNotificationModel activeNotificationModel : this.activeNotificationsInteractor.currentRepresentativeNotifications().values()) {
                OplusNotificationEntryEx notificationEntryEx = activeNotificationModel.getNotificationEntryEx();
                if (notificationEntryEx != null) {
                    notificationEntryEx.onNotificationExposure(activeNotificationModel, notificationVisibilityArrMapToNotificationVisibilitiesAr);
                }
            }
        }
        Object objWithContext = BuildersKt.withContext(this.bgDispatcher, new AnonymousClass3(notificationVisibilityArrMapToNotificationVisibilitiesAr, notificationVisibilityArrMapToNotificationVisibilitiesAr2, map, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLogger
    public void onLockscreenOrShadeInteractive(boolean z, List<ActiveNotificationModel> list) {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C16451(z, list, null), 7);
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLogger
    public void onLockscreenOrShadeNotInteractive(List<ActiveNotificationModel> list) {
        this.visibilityLogger.mo11133trySendJP2dKIU(new VisibilityAction.Clear(list.size()));
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLogger, com.android.systemui.statusbar.notification.stack.ui.view.NotificationRowStatsLogger
    public void onNotificationExpansionChanged(String str, boolean z, int i, boolean z2) {
        ExpansionState expansionState = new ExpansionState(str, z, i, z2);
        this.expansionStates.put(str, expansionState);
        maybeLogNotificationExpansionChange(expansionState);
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLogger
    public void onNotificationLocationsChanged(Callable<Map<String, Integer>> callable, Map<String, Integer> map) throws Exception {
        Channel channel = this.visibilityLogger;
        Map<String, Integer> mapCall = callable.call();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapCall.size()));
        Iterator<T> it = mapCall.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            String str = (String) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            Integer num = map.get(entry.getKey());
            linkedHashMap.put(key, new VisibilityState(str, iIntValue, num != null ? num.intValue() : -1));
        }
        channel.mo11133trySendJP2dKIU(new VisibilityAction.Change(linkedHashMap, map.size()));
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLogger
    public void onNotificationRemoved(String str) {
        this.expansionStates.remove(str);
        this.lastReportedExpansionValues.remove(str);
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLogger
    public void onNotificationUpdated(String str) {
        this.lastReportedExpansionValues.remove(str);
    }

    public final void updateExpansionStates(Map map, Map map2) {
        for (Map.Entry<String, ExpansionState> entry : this.expansionStates.entrySet()) {
            String key = entry.getKey();
            ExpansionState value = entry.getValue();
            if (map.containsKey(key)) {
                ExpansionState expansionStateCopy$default = ExpansionState.copy$default(value, true, ((VisibilityState) MapsKt__MapsKt.getValue(map, key)).getLocation());
                this.expansionStates.put(key, expansionStateCopy$default);
                maybeLogNotificationExpansionChange(expansionStateCopy$default);
            }
            if (map2.containsKey(key)) {
                this.expansionStates.put(key, ExpansionState.copy$default(value, false, ((VisibilityState) MapsKt__MapsKt.getValue(map2, key)).getLocation()));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ExpansionState {
        public final boolean isExpanded;
        public final boolean isUserAction;
        private final String key;
        public final int location;
        public final boolean visible;

        public ExpansionState(String str, boolean z, int i, boolean z2) {
            this(str, z2, z, (i & 5) != 0, i);
        }

        public static /* synthetic */ ExpansionState copy$default(ExpansionState expansionState, boolean z, int i) {
            return expansionState.copy(expansionState.key, expansionState.isUserAction, expansionState.isExpanded, z, i);
        }

        public final String component1() {
            return this.key;
        }

        public final ExpansionState copy(String str, boolean z, boolean z2, boolean z3, int i) {
            return new ExpansionState(str, z, z2, z3, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ExpansionState)) {
                return false;
            }
            ExpansionState expansionState = (ExpansionState) obj;
            return Intrinsics.areEqual(this.key, expansionState.key) && this.isUserAction == expansionState.isUserAction && this.isExpanded == expansionState.isExpanded && this.visible == expansionState.visible && this.location == expansionState.location;
        }

        public final String getKey() {
            return this.key;
        }

        public final int getLocation() {
            return this.location;
        }

        public final boolean getVisible() {
            return this.visible;
        }

        public final int hashCode() {
            return Integer.hashCode(this.location) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.key.hashCode() * 31, 31, this.isUserAction), 31, this.isExpanded), 31, this.visible);
        }

        public String toString() {
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("ExpansionState(key=", this.key, ", isUserAction=", this.isUserAction, ", isExpanded=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(", visible=", ", location=", sbM, this.isExpanded, this.visible);
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.location, ")", sbM);
        }

        public ExpansionState(String str, boolean z, boolean z2, boolean z3, int i) {
            this.key = str;
            this.isUserAction = z;
            this.isExpanded = z2;
            this.visible = z3;
            this.location = i;
        }
    }
}
