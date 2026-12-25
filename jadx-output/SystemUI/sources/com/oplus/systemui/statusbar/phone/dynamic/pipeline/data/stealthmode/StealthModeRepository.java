package com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.stealthmode;

import android.content.Context;
import android.os.SystemProperties;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplusos.systemui.common.feature.VolumeFeatureOption;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StealthModeRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "StealthModeRepository";
    private final StateFlow _stealthModeState;
    private final Context context;
    private final StateFlow stealthModeState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public StealthModeRepository(Context context, CoroutineScope coroutineScope) {
        this.context = context;
        boolean z = SystemProperties.getBoolean("debug.systemui_stealth_mode", false);
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new StealthModeRepository$_stealthModeState$1(this, null)));
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowDistinctUntilChanged, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        this._stealthModeState = stateFlowStateIn;
        if (!z) {
            VolumeFeatureOption.INSTANCE.getClass();
            if (!VolumeFeatureOption.isSupportsStealthMode()) {
                stateFlowStateIn = StateFlowKt.MutableStateFlow(bool);
            }
        }
        this.stealthModeState = stateFlowStateIn;
    }

    public final StateFlow getStealthModeState() {
        return this.stealthModeState;
    }
}
