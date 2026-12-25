package com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel;

import android.content.Context;
import android.content.res.Resources;
import com.android.systemui.R;
import com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.stealthmode.StealthModeRepository;
import com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.DynamicIconModel;
import com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.IconSource;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StealthModeDynamicViewModel implements DynamicIconViewModel {
    public static final Companion Companion = new Companion();
    private static final String TAG = "StealthModeDynamicViewModel";
    private final DynamicIconModel defaultIconModel;
    private final StateFlow iconModel;
    private final String slot;
    private final String text;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public StealthModeDynamicViewModel(Context context, CoroutineScope coroutineScope, StealthModeRepository stealthModeRepository) throws Resources.NotFoundException {
        String string = context.getResources().getString(R.string.status_bar_stealth_mode);
        this.slot = string;
        String string2 = context.getResources().getString(R.string.oplus_vip_mode_protection);
        this.text = string2;
        this.defaultIconModel = new DynamicIconModel(3, 30, string2, -1L, new IconSource.ResourceIconSource(R.drawable.stat_stealth_mode, false), string, string2);
        StateFlow stealthModeState = stealthModeRepository.getStealthModeState();
        StealthModeDynamicViewModel$special$$inlined$map$1 stealthModeDynamicViewModel$special$$inlined$map$1 = new StealthModeDynamicViewModel$special$$inlined$map$1();
        stealthModeDynamicViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = stealthModeState;
        stealthModeDynamicViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.iconModel = FlowKt.stateIn(FlowKt.distinctUntilChanged(stealthModeDynamicViewModel$special$$inlined$map$1), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), null);
    }

    @Override // com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicIconViewModel
    public StateFlow getIconModel() {
        return this.iconModel;
    }
}
