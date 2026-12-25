package com.android.settingslib.devicestate;

import android.hardware.devicestate.DeviceState;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PostureDeviceStateConverter$$ExternalSyntheticLambda1 implements Function {
    public /* synthetic */ PostureDeviceStateConverter f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Integer.valueOf(PostureDeviceStateConverter.toPosture((DeviceState) obj));
    }
}
