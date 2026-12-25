package com.android.systemui.keyguard.data.repository;

import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DevicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ DevicePostureRepositoryImpl f$0;
    public /* synthetic */ DevicePostureRepositoryImpl$currentDevicePosture$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DevicePostureRepositoryImpl devicePostureRepositoryImpl = this.f$0;
        ((DevicePostureControllerImpl) devicePostureRepositoryImpl.postureController).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
