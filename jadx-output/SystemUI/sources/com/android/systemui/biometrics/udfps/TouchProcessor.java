package com.android.systemui.biometrics.udfps;

import android.view.MotionEvent;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface TouchProcessor {
    TouchProcessorResult processTouch(MotionEvent motionEvent, int i, UdfpsOverlayParams udfpsOverlayParams);
}
