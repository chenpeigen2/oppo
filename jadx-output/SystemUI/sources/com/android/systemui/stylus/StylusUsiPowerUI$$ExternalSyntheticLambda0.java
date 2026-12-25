package com.android.systemui.stylus;

import android.view.InputDevice;
import com.android.systemui.shared.hardware.InputDeviceKt;
import com.android.systemui.stylus.StylusUsiPowerUI;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StylusUsiPowerUI$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InputDevice inputDevice = (InputDevice) obj;
        StylusUsiPowerUI.Companion companion = StylusUsiPowerUI.Companion;
        return Boolean.valueOf(InputDeviceKt.isAnyStylusSource(inputDevice) && inputDevice.getBluetoothAddress() != null);
    }
}
