package com.android.systemui.statusbar.phone;

import android.os.Vibrator;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CentralSurfacesCommandQueueCallbacks$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ CentralSurfacesCommandQueueCallbacks f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((Vibrator) obj).vibrate(this.f$0.mCameraLaunchGestureVibrationEffect, CentralSurfacesCommandQueueCallbacks.HARDWARE_FEEDBACK_VIBRATION_ATTRIBUTES);
    }
}
