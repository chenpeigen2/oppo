package com.android.systemui.communal.domain.preconditions;

import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommonSetupPreconditionsImpl$isDeviceReady$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ CommonSetupPreconditionsImpl f$0;
    public /* synthetic */ CommonSetupPreconditionsImpl$isDeviceReady$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CommonSetupPreconditionsImpl commonSetupPreconditionsImpl = this.f$0;
        CommonSetupPreconditionsImpl$isDeviceReady$1$callback$1 commonSetupPreconditionsImpl$isDeviceReady$1$callback$1 = this.f$1;
        DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) commonSetupPreconditionsImpl.deviceProvisionedController;
        deviceProvisionedControllerImpl.getClass();
        deviceProvisionedControllerImpl.removeCallback((DeviceProvisionedController.DeviceProvisionedListener) commonSetupPreconditionsImpl$isDeviceReady$1$callback$1);
        return Unit.INSTANCE;
    }
}
