package com.android.systemui.statusbar.pipeline.mobile.data.model;

import android.os.PersistableBundle;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BooleanCarrierConfig {
    private final MutableStateFlow _configValue;
    private final StateFlow config;
    private final String key;

    public BooleanCarrierConfig(String str, PersistableBundle persistableBundle) {
        this.key = str;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(persistableBundle.getBoolean(str)));
        this._configValue = MutableStateFlow;
        this.config = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow getConfig() {
        return this.config;
    }

    public final String getKey() {
        return this.key;
    }

    public String toString() {
        return this.key + "=" + this.config.getValue();
    }

    public final void update(PersistableBundle persistableBundle) {
        this._configValue.setValue(Boolean.valueOf(persistableBundle.getBoolean(this.key)));
    }
}
