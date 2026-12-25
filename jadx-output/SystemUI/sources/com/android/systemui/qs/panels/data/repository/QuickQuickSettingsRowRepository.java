package com.android.systemui.qs.panels.data.repository;

import android.content.res.Resources;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickQuickSettingsRowRepository {
    private final Resources resources;
    private final Flow rows;

    public QuickQuickSettingsRowRepository(Resources resources, ConfigurationRepository configurationRepository) {
        this.resources = resources;
        Flow flowOnStart = FlowKt.onStart(configurationRepository.getOnConfigurationChange(), new QuickQuickSettingsRowRepository$special$$inlined$emitOnStart$1(2, null));
        QuickQuickSettingsRowRepository$special$$inlined$map$1 quickQuickSettingsRowRepository$special$$inlined$map$1 = new QuickQuickSettingsRowRepository$special$$inlined$map$1();
        quickQuickSettingsRowRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        quickQuickSettingsRowRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.rows = quickQuickSettingsRowRepository$special$$inlined$map$1;
    }

    public final Flow getRows() {
        return this.rows;
    }
}
