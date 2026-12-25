package com.android.systemui.retail.data.repository.impl;

import com.android.systemui.retail.data.repository.RetailModeRepository;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RetailModeSettingsRepository implements RetailModeRepository {
    public static final Companion Companion = new Companion();
    private static final String RETAIL_MODE_SETTING = "device_demo_mode";
    private final StateFlow retailMode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public RetailModeSettingsRepository(GlobalSettings globalSettings, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope) {
        Flow flowOnStart = FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new RetailModeSettingsRepository$retailMode$1(globalSettings, null)), new RetailModeSettingsRepository$retailMode$2(2, null));
        RetailModeSettingsRepository$special$$inlined$map$1 retailModeSettingsRepository$special$$inlined$map$1 = new RetailModeSettingsRepository$special$$inlined$map$1();
        retailModeSettingsRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        retailModeSettingsRepository$special$$inlined$map$1.$globalSettings$inlined = globalSettings;
        VarHandle.storeStoreFence();
        this.retailMode = FlowKt.stateIn(FlowKt.flowOn(retailModeSettingsRepository$special$$inlined$map$1, coroutineDispatcher), coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
    }

    @Override // com.android.systemui.retail.data.repository.RetailModeRepository
    public /* bridge */ /* synthetic */ boolean getInRetailMode() {
        return super.getInRetailMode();
    }

    @Override // com.android.systemui.retail.data.repository.RetailModeRepository
    public StateFlow getRetailMode() {
        return this.retailMode;
    }
}
