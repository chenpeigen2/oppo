package com.android.settingslib.devicestate;

import android.hardware.devicestate.DeviceState;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PostureDeviceStateConverter$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ PostureDeviceStateConverter f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return PostureDeviceStateConverter.toPosture((DeviceState) obj) != -1;
    }
}
