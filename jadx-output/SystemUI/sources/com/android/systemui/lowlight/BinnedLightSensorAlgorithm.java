package com.android.systemui.lowlight;

import com.android.systemui.lowlight.AmbientLightModeMonitor;
import com.android.systemui.lowlight.LowLightBehaviorCoreStartable$isLowLightFromSensor$1$1$1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BinnedLightSensorAlgorithm implements AmbientLightModeMonitor.DebounceAlgorithm {
    public static final Companion Companion = new Companion();
    private AmbientLightModeMonitor.Callback callback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.android.systemui.lowlight.AmbientLightModeMonitor.DebounceAlgorithm
    public final void onUpdateLightSensorEvent(float f) {
        AmbientLightModeMonitor.Callback callback = this.callback;
        if (callback != null) {
            ((LowLightBehaviorCoreStartable$isLowLightFromSensor$1$1$1.AnonymousClass1) callback).$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Integer.valueOf(f > 1.5f ? 0 : 1));
        }
    }

    @Override // com.android.systemui.lowlight.AmbientLightModeMonitor.DebounceAlgorithm
    public void start(AmbientLightModeMonitor.Callback callback) {
        this.callback = callback;
    }

    @Override // com.android.systemui.lowlight.AmbientLightModeMonitor.DebounceAlgorithm
    public final void stop() {
        this.callback = null;
    }
}
