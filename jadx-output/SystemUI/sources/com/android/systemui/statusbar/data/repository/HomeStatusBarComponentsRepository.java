package com.android.systemui.statusbar.data.repository;

import com.android.systemui.statusbar.core.StatusBarInitializer;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class HomeStatusBarComponentsRepository implements StatusBarInitializer.StatusBarViewLifecycleListener {
    private final MutableStateFlow _componentsByDisplayId;
    private final StateFlow componentsByDisplayId;

    public HomeStatusBarComponentsRepository() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(MapsKt__MapsKt.emptyMap());
        this._componentsByDisplayId = MutableStateFlow;
        this.componentsByDisplayId = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow getComponentsByDisplayId() {
        return this.componentsByDisplayId;
    }

    @Override // com.android.systemui.statusbar.core.StatusBarInitializer.StatusBarViewLifecycleListener
    public void onStatusBarViewDestroyed(HomeStatusBarComponent homeStatusBarComponent) {
        MutableStateFlow mutableStateFlow = this._componentsByDisplayId;
        mutableStateFlow.setValue(MapsKt__MapsKt.minus((Map<? extends Integer, ? extends V>) mutableStateFlow.getValue(), Integer.valueOf(homeStatusBarComponent.getDisplayId())));
    }

    @Override // com.android.systemui.statusbar.core.StatusBarInitializer.StatusBarViewLifecycleListener
    public void onStatusBarViewInitialized(HomeStatusBarComponent homeStatusBarComponent) {
        MutableStateFlow mutableStateFlow = this._componentsByDisplayId;
        mutableStateFlow.setValue(MapsKt__MapsKt.plus((Map) mutableStateFlow.getValue(), TuplesKt.to(Integer.valueOf(homeStatusBarComponent.getDisplayId()), homeStatusBarComponent)));
    }
}
