package com.android.systemui.statusbar.policy.data.repository;

import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class DeviceProvisioningRepositoryImpl$isDeviceProvisioned$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DeviceProvisioningRepositoryImpl f$0;
    public /* synthetic */ DeviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DeviceProvisioningRepositoryImpl deviceProvisioningRepositoryImpl = this.f$0;
        DeviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1 deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1 = this.f$1;
        DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) deviceProvisioningRepositoryImpl.deviceProvisionedController;
        deviceProvisionedControllerImpl.getClass();
        deviceProvisionedControllerImpl.removeCallback((DeviceProvisionedController.DeviceProvisionedListener) deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1);
        return Unit.INSTANCE;
    }
}
