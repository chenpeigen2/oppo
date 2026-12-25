package com.android.systemui.shared.hardware;

import android.view.InputDevice;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InputManagerKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zIsInternalStylusSource;
        InputDevice inputDevice = (InputDevice) obj;
        switch (this.$r8$classId) {
            case 0:
                zIsInternalStylusSource = InputDeviceKt.isInternalStylusSource(inputDevice);
                break;
            case 1:
                zIsInternalStylusSource = InputDeviceKt.isExternalStylusSource(inputDevice);
                break;
            default:
                zIsInternalStylusSource = InputDeviceKt.isAnyStylusSource(inputDevice);
                break;
        }
        return Boolean.valueOf(zIsInternalStylusSource);
    }
}
