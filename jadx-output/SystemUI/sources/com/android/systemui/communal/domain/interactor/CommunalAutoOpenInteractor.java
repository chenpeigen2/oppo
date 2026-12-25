package com.android.systemui.communal.domain.interactor;

import com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor;
import com.android.systemui.dock.DockManager;
import com.android.systemui.statusbar.pipeline.battery.domain.interactor.BatteryInteractor;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalAutoOpenInteractor {
    public final boolean allowSwipeAlways;
    private final CoroutineContext backgroundContext;
    private final DockManager dockManager;
    private final Flow isDevicePluggedIn;
    private final PosturingInteractor posturingInteractor;
    private final Flow shouldAutoOpen;
    private final Flow suppressionReason;

    public CommunalAutoOpenInteractor(CommunalSettingsInteractor communalSettingsInteractor, CoroutineContext coroutineContext, BatteryInteractor batteryInteractor, PosturingInteractor posturingInteractor, DockManager dockManager, boolean z) {
        this.backgroundContext = coroutineContext;
        this.posturingInteractor = posturingInteractor;
        this.dockManager = dockManager;
        this.allowSwipeAlways = z;
        this.isDevicePluggedIn = batteryInteractor.isPluggedIn();
        Flow flowFlowOn = FlowKt.flowOn(LatestConflatedKt.flatMapLatestConflated(communalSettingsInteractor.getWhenToStartHub(), new CommunalAutoOpenInteractor$shouldAutoOpen$1(this, null)), coroutineContext);
        this.shouldAutoOpen = flowFlowOn;
        CommunalAutoOpenInteractor$special$$inlined$map$1 communalAutoOpenInteractor$special$$inlined$map$1 = new CommunalAutoOpenInteractor$special$$inlined$map$1();
        communalAutoOpenInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFlowOn;
        communalAutoOpenInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.suppressionReason = communalAutoOpenInteractor$special$$inlined$map$1;
    }

    public final Flow getShouldAutoOpen() {
        return this.shouldAutoOpen;
    }

    public final Flow getSuppressionReason() {
        return this.suppressionReason;
    }
}
