package com.oplusos.systemui.navigationbar.devicestate;

import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DeviceStateController$1$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ DeviceStateController.AnonymousClass1 f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((DeviceStateController.StateChangedListener) obj).onStateChanged(this.f$0.this$0.mFoldState);
    }
}
