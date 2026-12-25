package com.android.systemui.user.domain.interactor;

import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import kotlin.Result;
import kotlin.Unit;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class GuestUserInteractor$onDeviceBootCompleted$1$1$callback$1 implements DeviceProvisionedController.DeviceProvisionedListener {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ GuestUserInteractor this$0;

    @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
    public final void onDeviceProvisionedChanged() {
        this.$continuation.resumeWith(Result.m10817constructorimpl(Unit.INSTANCE));
        DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) this.this$0.deviceProvisionedController;
        deviceProvisionedControllerImpl.getClass();
        deviceProvisionedControllerImpl.removeCallback((DeviceProvisionedController.DeviceProvisionedListener) this);
    }
}
