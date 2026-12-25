package com.android.systemui.shade;

import com.android.systemui.settings.UserTracker;
import com.android.systemui.tuner.TunerService;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PulsingGestureListener$tunable$1 implements TunerService.Tunable {
    public /* synthetic */ UserTracker $userTracker;
    public /* synthetic */ PulsingGestureListener this$0;

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        UserTracker userTracker = this.$userTracker;
        PulsingGestureListener pulsingGestureListener = this.this$0;
        if (Intrinsics.areEqual(str, "doze_pulse_on_double_tap")) {
            pulsingGestureListener.doubleTapEnabled = pulsingGestureListener.ambientDisplayConfiguration.doubleTapGestureEnabled(userTracker.getUserId());
        } else if (Intrinsics.areEqual(str, "doze_tap_gesture")) {
            pulsingGestureListener.singleTapEnabled = pulsingGestureListener.ambientDisplayConfiguration.tapGestureEnabled(userTracker.getUserId());
        }
    }
}
