package com.android.systemui.ambient.lowlight.dagger;

import com.android.systemui.ambient.lowlight.AmbientSuppressionLowLightAction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface AmbientSuppressionComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        AmbientSuppressionComponent create(int i);
    }

    AmbientSuppressionLowLightAction getLowLightAction();
}
