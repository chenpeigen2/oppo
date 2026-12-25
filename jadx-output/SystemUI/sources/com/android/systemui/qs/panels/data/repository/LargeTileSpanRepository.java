package com.android.systemui.qs.panels.data.repository;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LargeTileSpanRepository {
    private static final Companion Companion = new Companion();
    public final int defaultTileMaxWidth;
    private final Resources resources;
    private final Flow tileMaxWidth;
    private final Flow useExtraLargeTiles;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public LargeTileSpanRepository(Resources resources, ConfigurationRepository configurationRepository) {
        this.resources = resources;
        Flow flowOnStart = FlowKt.onStart(configurationRepository.getOnConfigurationChange(), new LargeTileSpanRepository$special$$inlined$emitOnStart$1(2, null));
        LargeTileSpanRepository$$ExternalSyntheticLambda0 largeTileSpanRepository$$ExternalSyntheticLambda0 = new LargeTileSpanRepository$$ExternalSyntheticLambda0(0);
        largeTileSpanRepository$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowConflate = FlowKt.conflate(flowOnStart);
        LargeTileSpanRepository$special$$inlined$mapDirect$1 largeTileSpanRepository$special$$inlined$mapDirect$1 = new LargeTileSpanRepository$special$$inlined$mapDirect$1(0);
        largeTileSpanRepository$special$$inlined$mapDirect$1.$this_unsafeTransform$inlined = flowConflate;
        largeTileSpanRepository$special$$inlined$mapDirect$1.$callee$inlined = largeTileSpanRepository$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        this.useExtraLargeTiles = FlowKt.distinctUntilChanged(largeTileSpanRepository$special$$inlined$mapDirect$1);
        Flow flowOnStart2 = FlowKt.onStart(configurationRepository.getOnConfigurationChange(), new LargeTileSpanRepository$special$$inlined$emitOnStart$2(2, null));
        LargeTileSpanRepository$$ExternalSyntheticLambda0 largeTileSpanRepository$$ExternalSyntheticLambda02 = new LargeTileSpanRepository$$ExternalSyntheticLambda0(1);
        largeTileSpanRepository$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowConflate2 = FlowKt.conflate(flowOnStart2);
        LargeTileSpanRepository$special$$inlined$mapDirect$1 largeTileSpanRepository$special$$inlined$mapDirect$12 = new LargeTileSpanRepository$special$$inlined$mapDirect$1(1);
        largeTileSpanRepository$special$$inlined$mapDirect$12.$this_unsafeTransform$inlined = flowConflate2;
        largeTileSpanRepository$special$$inlined$mapDirect$12.$callee$inlined = largeTileSpanRepository$$ExternalSyntheticLambda02;
        VarHandle.storeStoreFence();
        this.tileMaxWidth = FlowKt.distinctUntilChanged(largeTileSpanRepository$special$$inlined$mapDirect$12);
        this.defaultTileMaxWidth = 2;
    }

    public final int getCurrentTileMaxWidth() {
        return this.resources.getInteger(R.integer.quick_settings_infinite_grid_tile_max_width);
    }

    public final boolean getCurrentUseExtraLargeTiles() {
        return this.resources.getConfiguration().fontScale >= 1.8f;
    }

    public final int getDefaultTileMaxWidth() {
        return this.defaultTileMaxWidth;
    }

    public final Flow getTileMaxWidth() {
        return this.tileMaxWidth;
    }

    public final Flow getUseExtraLargeTiles() {
        return this.useExtraLargeTiles;
    }
}
