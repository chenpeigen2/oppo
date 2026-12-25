package com.android.systemui.lowlight.dagger;

import com.android.systemui.lowlight.AmbientLightModeMonitor;
import com.android.systemui.lowlight.shared.model.LightSensor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AmbientLightModeComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        AmbientLightModeComponent create(LightSensor lightSensor);
    }

    AmbientLightModeMonitor getAmbientLightModeMonitor();
}
