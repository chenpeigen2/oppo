package com.android.systemui.qs.pipeline.data.repository;

import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class QSSettingsRestoredBroadcastRepository$onUserSetupChangedForSomeUser$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ QSSettingsRestoredBroadcastRepository f$0;
    public /* synthetic */ QSSettingsRestoredBroadcastRepository$onUserSetupChangedForSomeUser$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        QSSettingsRestoredBroadcastRepository qSSettingsRestoredBroadcastRepository = this.f$0;
        QSSettingsRestoredBroadcastRepository$onUserSetupChangedForSomeUser$1$callback$1 qSSettingsRestoredBroadcastRepository$onUserSetupChangedForSomeUser$1$callback$1 = this.f$1;
        DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) qSSettingsRestoredBroadcastRepository.deviceProvisionedController;
        deviceProvisionedControllerImpl.getClass();
        deviceProvisionedControllerImpl.removeCallback((DeviceProvisionedController.DeviceProvisionedListener) qSSettingsRestoredBroadcastRepository$onUserSetupChangedForSomeUser$1$callback$1);
        return Unit.INSTANCE;
    }
}
