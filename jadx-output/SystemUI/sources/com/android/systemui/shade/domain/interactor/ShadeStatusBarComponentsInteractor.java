package com.android.systemui.shade.domain.interactor;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.app.tracing.FlowTracing;
import com.android.app.tracing.TraceStateLogger;
import com.android.systemui.statusbar.data.repository.HomeStatusBarComponentsRepository;
import com.android.systemui.statusbar.disableflags.data.repository.DisableFlagsRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShadeStatusBarComponentsInteractor {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "ShadeStatusBarComponentsInteractor";
    private final CoroutineScope bgScope;
    private final StateFlow disableFlags;
    private final StateFlow homeStatusBarComponent;
    private final Flow ongoingActivityChipsViewModel;
    private final PerDisplayRepository perDisplaySubcomponentRepository;
    private final StateFlow phoneStatusBarViewController;
    private final StateFlow shadeDisplayId;
    private final Flow systemStatusEventAnimationInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ShadeStatusBarComponentsInteractor(CoroutineScope coroutineScope, ShadeDisplaysInteractor shadeDisplaysInteractor, HomeStatusBarComponentsRepository homeStatusBarComponentsRepository, PerDisplayRepository perDisplayRepository) {
        this.bgScope = coroutineScope;
        this.perDisplaySubcomponentRepository = perDisplayRepository;
        StateFlow displayId = shadeDisplaysInteractor.getDisplayId();
        this.shadeDisplayId = displayId;
        FlowTracing flowTracing = FlowTracing.INSTANCE;
        Flow flowOnEach = FlowKt.onEach(FlowKt.combine(displayId, homeStatusBarComponentsRepository.getComponentsByDisplayId(), new ShadeStatusBarComponentsInteractor$homeStatusBarComponent$1(3, null)), new ShadeStatusBarComponentsInteractor$special$$inlined$traceEach$default$1(new TraceStateLogger("ShadeStatusBarComponentsInteractor#homeStatusBarComponent", false, false, true, 6), null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowOnEach, coroutineScope, companion.getEagerly(), null);
        this.homeStatusBarComponent = stateFlowStateIn;
        ShadeStatusBarComponentsInteractor$special$$inlined$map$1 shadeStatusBarComponentsInteractor$special$$inlined$map$1 = new ShadeStatusBarComponentsInteractor$special$$inlined$map$1();
        shadeStatusBarComponentsInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.phoneStatusBarViewController = FlowKt.stateIn(FlowKt.onEach(shadeStatusBarComponentsInteractor$special$$inlined$map$1, new ShadeStatusBarComponentsInteractor$special$$inlined$traceEach$default$2(new TraceStateLogger("ShadeStatusBarComponentsInteractor#phoneStatusBarViewController", false, false, true, 6), null)), coroutineScope, companion.getEagerly(), null);
        ShadeStatusBarComponentsInteractor$special$$inlined$map$2 shadeStatusBarComponentsInteractor$special$$inlined$map$2 = new ShadeStatusBarComponentsInteractor$special$$inlined$map$2(0);
        shadeStatusBarComponentsInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = displayId;
        shadeStatusBarComponentsInteractor$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.ongoingActivityChipsViewModel = FlowKt.filterNotNull(shadeStatusBarComponentsInteractor$special$$inlined$map$2);
        this.disableFlags = FlowKt.stateIn(FlowKt.onEach(FlowKt.transformLatest(displayId, new ShadeStatusBarComponentsInteractor$special$$inlined$flatMapLatest$1(null, this)), new ShadeStatusBarComponentsInteractor$special$$inlined$traceEach$default$3(new TraceStateLogger("ShadeStatusBarComponentsInteractor#disableFlagsInteractor", false, false, true, 6), null)), coroutineScope, companion.getEagerly(), DisableFlagsRepository.Companion.getDISABLE_FLAGS_DEFAULT());
        ShadeStatusBarComponentsInteractor$special$$inlined$map$2 shadeStatusBarComponentsInteractor$special$$inlined$map$22 = new ShadeStatusBarComponentsInteractor$special$$inlined$map$2(1);
        shadeStatusBarComponentsInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = displayId;
        shadeStatusBarComponentsInteractor$special$$inlined$map$22.this$0 = this;
        VarHandle.storeStoreFence();
        this.systemStatusEventAnimationInteractor = FlowKt.filterNotNull(shadeStatusBarComponentsInteractor$special$$inlined$map$22);
    }

    public final StateFlow getDisableFlags() {
        return this.disableFlags;
    }

    public final Flow getOngoingActivityChipsViewModel() {
        return this.ongoingActivityChipsViewModel;
    }

    public final StateFlow getPhoneStatusBarViewController() {
        return this.phoneStatusBarViewController;
    }

    public final Flow getSystemStatusEventAnimationInteractor() {
        return this.systemStatusEventAnimationInteractor;
    }
}
