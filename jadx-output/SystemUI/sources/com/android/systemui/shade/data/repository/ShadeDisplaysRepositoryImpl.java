package com.android.systemui.shade.data.repository;

import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.shade.display.ShadeDisplayPolicy;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ShadeDisplaysRepositoryImpl implements MutableShadeDisplaysRepository {
    private final MutableStateFlow _committedDisplayId;
    private final StateFlow displayId;
    private final Flow displayIdFromPolicy;
    private final GlobalSettings globalSettings;
    private final Flow keyguardAwareDisplayPolicy;
    private final StateFlow mirroringEnabled;
    private final StateFlow pendingDisplayId;
    private final StateFlow policy;

    public ShadeDisplaysRepositoryImpl(GlobalSettings globalSettings, ShadeDisplayPolicy shadeDisplayPolicy, CoroutineScope coroutineScope, Set<ShadeDisplayPolicy> set, boolean z, KeyguardRepository keyguardRepository, DisplayRepository displayRepository) {
        this.globalSettings = globalSettings;
        Flow flowOnStart = FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(globalSettings, "shade_display_awareness"), new ShadeDisplaysRepositoryImpl$policy$1(2, null));
        ShadeDisplaysRepositoryImpl$special$$inlined$map$1 shadeDisplaysRepositoryImpl$special$$inlined$map$1 = new ShadeDisplaysRepositoryImpl$special$$inlined$map$1();
        shadeDisplaysRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        shadeDisplaysRepositoryImpl$special$$inlined$map$1.this$0 = this;
        shadeDisplaysRepositoryImpl$special$$inlined$map$1.$policies$inlined = set;
        shadeDisplaysRepositoryImpl$special$$inlined$map$1.$defaultPolicy$inlined = shadeDisplayPolicy;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(shadeDisplaysRepositoryImpl$special$$inlined$map$1);
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowDistinctUntilChanged, coroutineScope, companion.getEagerly(), shadeDisplayPolicy);
        this.policy = stateFlowStateIn;
        StateFlow stateFlowIsMirroringEnabled = displayRepository.isMirroringEnabled();
        this.mirroringEnabled = stateFlowIsMirroringEnabled;
        Flow flowCombine = FlowKt.combine(FlowKt.transformLatest(stateFlowStateIn, new ShadeDisplaysRepositoryImpl$special$$inlined$flatMapLatest$1(3, null)), displayRepository.getDisplayIds(), stateFlowIsMirroringEnabled, new ShadeDisplaysRepositoryImpl$displayIdFromPolicy$2(4, null));
        this.displayIdFromPolicy = flowCombine;
        flowCombine = z ? FlowKt.flowCombine(keyguardRepository.isKeyguardShowing(), flowCombine, new ShadeDisplaysRepositoryImpl$keyguardAwareDisplayPolicy$1(3, null)) : flowCombine;
        this.keyguardAwareDisplayPolicy = flowCombine;
        this.pendingDisplayId = FlowKt.stateIn(flowCombine, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(0);
        this._committedDisplayId = MutableStateFlow;
        this.displayId = MutableStateFlow;
    }

    @Override // com.android.systemui.shade.data.repository.MutableShadeDisplaysRepository, com.android.systemui.shade.data.repository.ShadeDisplaysRepository
    public ShadeDisplayPolicy getCurrentPolicy() {
        return (ShadeDisplayPolicy) this.policy.getValue();
    }

    @Override // com.android.systemui.shade.data.repository.MutableShadeDisplaysRepository, com.android.systemui.shade.data.repository.ShadeDisplaysRepository
    public StateFlow getDisplayId() {
        return this.displayId;
    }

    @Override // com.android.systemui.shade.data.repository.MutableShadeDisplaysRepository, com.android.systemui.shade.data.repository.ShadeDisplaysRepository
    public StateFlow getPendingDisplayId() {
        return this.pendingDisplayId;
    }

    public final void onDisplayChangedSucceeded(int i) {
        this._committedDisplayId.setValue(Integer.valueOf(i));
    }
}
