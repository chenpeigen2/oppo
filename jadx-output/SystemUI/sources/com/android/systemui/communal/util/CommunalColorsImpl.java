package com.android.systemui.communal.util;

import android.R;
import android.content.Context;
import android.graphics.Color;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class CommunalColorsImpl implements CommunalColors {
    private final StateFlow backgroundColor;
    private final Context context;

    public CommunalColorsImpl(CoroutineScope coroutineScope, Context context, ConfigurationInteractor configurationInteractor) {
        this.context = context;
        Flow onAnyConfigurationChange = configurationInteractor.getOnAnyConfigurationChange();
        CommunalColorsImpl$special$$inlined$map$1 communalColorsImpl$special$$inlined$map$1 = new CommunalColorsImpl$special$$inlined$map$1();
        communalColorsImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = onAnyConfigurationChange;
        communalColorsImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.backgroundColor = FlowKt.stateIn(communalColorsImpl$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), loadBackgroundColor());
    }

    @Override // com.android.systemui.communal.util.CommunalColors
    public StateFlow getBackgroundColor() {
        return this.backgroundColor;
    }

    public final Color loadBackgroundColor() {
        return Color.valueOf(this.context.getColor(R.color.profile_badge_2));
    }
}
