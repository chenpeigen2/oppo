package com.android.systemui.statusbar.quickactions.av.domain.interactor;

import com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractorImpl;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AvControlsChipInteractorImpl$_sensorsState$1$callback$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        boolean z = this.f$1;
        AvControlsChipInteractorImpl.BlockedSensorInfo blockedSensorInfo = (AvControlsChipInteractorImpl.BlockedSensorInfo) obj;
        return i != 1 ? i != 2 ? blockedSensorInfo : blockedSensorInfo.copy(z, blockedSensorInfo.micBlocked) : blockedSensorInfo.copy(blockedSensorInfo.cameraBlocked, z);
    }
}
