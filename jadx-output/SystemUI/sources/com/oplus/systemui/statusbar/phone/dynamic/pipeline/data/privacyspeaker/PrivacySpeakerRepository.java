package com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.privacyspeaker;

import android.os.SystemProperties;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplusos.systemui.common.feature.StatusBarFeatureOption;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PrivacySpeakerRepository {
    public static final Companion Companion = new Companion();
    private static final String PRIVACY_CALL_MODE_KEY = "oplus_call_privacy_mode";
    private static final String TAG = "PrivacySpeakerRepository";
    private final StateFlow _callPrivacyMode;
    private final StateFlow callPrivacyMode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PrivacySpeakerRepository(GlobalSettings globalSettings, CoroutineScope coroutineScope) {
        boolean z = SystemProperties.getBoolean("debug.systemui_privacy_speaker", false);
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new PrivacySpeakerRepository$_callPrivacyMode$1(globalSettings, null));
        PrivacySpeakerRepository$special$$inlined$map$1 privacySpeakerRepository$special$$inlined$map$1 = new PrivacySpeakerRepository$special$$inlined$map$1();
        privacySpeakerRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
        privacySpeakerRepository$special$$inlined$map$1.$globalSettings$inlined = globalSettings;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(privacySpeakerRepository$special$$inlined$map$1);
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowDistinctUntilChanged, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        this._callPrivacyMode = stateFlowStateIn;
        if (!z) {
            StatusBarFeatureOption.INSTANCE.getClass();
            if (!StatusBarFeatureOption.isSupportPrivacyCallMode() || StatusBarFeatureOption.isSupportPrivacyNoiseMode()) {
                stateFlowStateIn = StateFlowKt.MutableStateFlow(bool);
            }
        }
        this.callPrivacyMode = stateFlowStateIn;
    }

    public final StateFlow getCallPrivacyMode() {
        return this.callPrivacyMode;
    }
}
