package com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel;

import android.content.Context;
import com.android.systemui.R;
import com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.dynamicevent.DynamicEventRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DynamicEventViewModel implements DynamicIconViewModel {
    private final StateFlow iconModel;
    private final String slot;

    public DynamicEventViewModel(Context context, CoroutineScope coroutineScope, DynamicEventRepository dynamicEventRepository) {
        this.slot = context.getResources().getString(R.string.status_bar_dynamic_info);
        StateFlow dynamicEventFlow = dynamicEventRepository.getDynamicEventFlow();
        DynamicEventViewModel$special$$inlined$map$1 dynamicEventViewModel$special$$inlined$map$1 = new DynamicEventViewModel$special$$inlined$map$1();
        dynamicEventViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = dynamicEventFlow;
        dynamicEventViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.iconModel = FlowKt.stateIn(FlowKt.distinctUntilChanged(dynamicEventViewModel$special$$inlined$map$1), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), null);
    }

    @Override // com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicIconViewModel
    public StateFlow getIconModel() {
        return this.iconModel;
    }
}
