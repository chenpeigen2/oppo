package com.android.systemui.qs.panels.data.repository;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSColumnsRepository {
    private final Flow columns;
    public final int defaultColumns;
    private final Flow dualShadeColumns;
    private final Resources resources;
    private final Flow splitShadeColumns;

    public QSColumnsRepository(Resources resources, ConfigurationRepository configurationRepository) {
        this.resources = resources;
        int i = 2;
        Flow flowOnStart = FlowKt.onStart(configurationRepository.getOnConfigurationChange(), new QSColumnsRepository$special$$inlined$emitOnStart$1(2, null));
        int i2 = 0;
        QSColumnsRepository$$ExternalSyntheticLambda0 qSColumnsRepository$$ExternalSyntheticLambda0 = new QSColumnsRepository$$ExternalSyntheticLambda0(i2);
        qSColumnsRepository$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowConflate = FlowKt.conflate(flowOnStart);
        QSColumnsRepository$special$$inlined$mapDirect$1 qSColumnsRepository$special$$inlined$mapDirect$1 = new QSColumnsRepository$special$$inlined$mapDirect$1(i2);
        qSColumnsRepository$special$$inlined$mapDirect$1.$this_unsafeTransform$inlined = flowConflate;
        qSColumnsRepository$special$$inlined$mapDirect$1.$callee$inlined = qSColumnsRepository$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        this.splitShadeColumns = qSColumnsRepository$special$$inlined$mapDirect$1;
        Flow flowOnStart2 = FlowKt.onStart(configurationRepository.getOnConfigurationChange(), new QSColumnsRepository$special$$inlined$emitOnStart$2(2, null));
        int i3 = 1;
        QSColumnsRepository$$ExternalSyntheticLambda0 qSColumnsRepository$$ExternalSyntheticLambda02 = new QSColumnsRepository$$ExternalSyntheticLambda0(i3);
        qSColumnsRepository$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowConflate2 = FlowKt.conflate(flowOnStart2);
        QSColumnsRepository$special$$inlined$mapDirect$1 qSColumnsRepository$special$$inlined$mapDirect$12 = new QSColumnsRepository$special$$inlined$mapDirect$1(i3);
        qSColumnsRepository$special$$inlined$mapDirect$12.$this_unsafeTransform$inlined = flowConflate2;
        qSColumnsRepository$special$$inlined$mapDirect$12.$callee$inlined = qSColumnsRepository$$ExternalSyntheticLambda02;
        VarHandle.storeStoreFence();
        this.dualShadeColumns = qSColumnsRepository$special$$inlined$mapDirect$12;
        Flow flowOnStart3 = FlowKt.onStart(configurationRepository.getOnConfigurationChange(), new QSColumnsRepository$special$$inlined$emitOnStart$3(2, null));
        QSColumnsRepository$$ExternalSyntheticLambda0 qSColumnsRepository$$ExternalSyntheticLambda03 = new QSColumnsRepository$$ExternalSyntheticLambda0(i);
        qSColumnsRepository$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowConflate3 = FlowKt.conflate(flowOnStart3);
        QSColumnsRepository$special$$inlined$mapDirect$1 qSColumnsRepository$special$$inlined$mapDirect$13 = new QSColumnsRepository$special$$inlined$mapDirect$1(i);
        qSColumnsRepository$special$$inlined$mapDirect$13.$this_unsafeTransform$inlined = flowConflate3;
        qSColumnsRepository$special$$inlined$mapDirect$13.$callee$inlined = qSColumnsRepository$$ExternalSyntheticLambda03;
        VarHandle.storeStoreFence();
        this.columns = qSColumnsRepository$special$$inlined$mapDirect$13;
        this.defaultColumns = resources.getInteger(R.integer.quick_settings_infinite_grid_num_columns);
    }

    public final Flow getColumns() {
        return this.columns;
    }

    public final int getDefaultColumns() {
        return this.defaultColumns;
    }

    public final Flow getDualShadeColumns() {
        return this.dualShadeColumns;
    }

    public final Flow getSplitShadeColumns() {
        return this.splitShadeColumns;
    }
}
