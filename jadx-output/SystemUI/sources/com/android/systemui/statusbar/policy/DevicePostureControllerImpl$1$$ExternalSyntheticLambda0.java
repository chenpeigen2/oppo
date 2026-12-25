package com.android.systemui.statusbar.policy;

import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DevicePostureControllerImpl$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DevicePostureControllerImpl.AnonymousClass1 f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((DevicePostureController.Callback) obj).onPostureChanged(this.f$0.this$0.getDevicePosture());
        return Unit.INSTANCE;
    }
}
