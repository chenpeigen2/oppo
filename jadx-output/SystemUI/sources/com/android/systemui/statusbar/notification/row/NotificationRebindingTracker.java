package com.android.systemui.statusbar.notification.row;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.app.tracing.FlowTracing;
import com.android.app.tracing.TraceStateLogger;
import com.android.app.tracing.TraceUtils;
import com.android.app.tracing.TrackGroupUtils;
import com.android.systemui.CoreStartable;
import com.android.systemui.shade.ShadeStateTraceLogger;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationRebindingTracker implements CoreStartable {
    private final Flow activeKeys;
    private final CoroutineScope appScope;
    private final CoroutineScope bgScope;
    private final StateFlow rebindingInProgressCount;
    private final MutableStateFlow rebindingKeys;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface RebindFinishedCallback {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.NotificationRebindingTracker$trackRebinding$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements RebindFinishedCallback {
        public /* synthetic */ Function0 $endTrace;
        public /* synthetic */ String $key;
        public /* synthetic */ NotificationRebindingTracker this$0;
    }

    public NotificationRebindingTracker(ActiveNotificationsInteractor activeNotificationsInteractor, CoroutineScope coroutineScope, CoroutineScope coroutineScope2) {
        this.bgScope = coroutineScope;
        this.appScope = coroutineScope2;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(SetsKt__SetsKt.emptySet());
        this.rebindingKeys = MutableStateFlow;
        FlowTracing flowTracing = FlowTracing.INSTANCE;
        Flow allRepresentativeNotifications = activeNotificationsInteractor.getAllRepresentativeNotifications();
        NotificationRebindingTracker$special$$inlined$map$1 notificationRebindingTracker$special$$inlined$map$1 = new NotificationRebindingTracker$special$$inlined$map$1(0);
        notificationRebindingTracker$special$$inlined$map$1.$this_unsafeTransform$inlined = allRepresentativeNotifications;
        VarHandle.storeStoreFence();
        this.activeKeys = FlowKt.onEach(notificationRebindingTracker$special$$inlined$map$1, new NotificationRebindingTracker$special$$inlined$traceEach$default$1(new TraceStateLogger(TrackGroupUtils.trackGroup(ShadeStateTraceLogger.TRACK_GROUP_NAME, "activeKeys"), false, false, false, 6), null));
        FlowTracing flowTracing2 = FlowTracing.INSTANCE;
        NotificationRebindingTracker$special$$inlined$map$1 notificationRebindingTracker$special$$inlined$map$12 = new NotificationRebindingTracker$special$$inlined$map$1(1);
        notificationRebindingTracker$special$$inlined$map$12.$this_unsafeTransform$inlined = MutableStateFlow;
        VarHandle.storeStoreFence();
        String strTrackGroup = TrackGroupUtils.trackGroup(ShadeStateTraceLogger.TRACK_GROUP_NAME, "rebindingInProgressCount");
        this.rebindingInProgressCount = FlowKt.stateIn(FlowKt.onEach(flowTracing2.traceEmissionCount((Flow) notificationRebindingTracker$special$$inlined$map$12, strTrackGroup, false), new NotificationRebindingTracker$special$$inlined$traceEach$default$2(new TraceStateLogger(strTrackGroup, false, false, false, 6), null)), coroutineScope2, SharingStarted.Companion.getEagerly(), 0);
    }

    public final StateFlow getRebindingInProgressCount() {
        return this.rebindingInProgressCount;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.bgScope, null, null, new NotificationRebindingTracker$syncRebindingKeysWithActiveKeys$1(this, null), 3);
    }

    public final RebindFinishedCallback trackRebinding(String str) {
        Function0 function0TraceAsyncClosable = TraceUtils.traceAsyncClosable(4096L, "Notifications", "Rebinding", FileProvider$$ExternalSyntheticOutline0.m("Rebinding in progress for ", str));
        MutableStateFlow mutableStateFlow = this.rebindingKeys;
        mutableStateFlow.setValue(SetsKt___SetsKt.plus((Set<? extends String>) mutableStateFlow.getValue(), str));
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$endTrace = function0TraceAsyncClosable;
        anonymousClass1.this$0 = this;
        anonymousClass1.$key = str;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
