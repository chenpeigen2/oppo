package com.android.systemui.qs.tiles.impl.hearingdevices.domain.interactor;

import com.android.systemui.statusbar.policy.BluetoothControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HearingDevicesTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ HearingDevicesTileDataInteractor f$0;
    public /* synthetic */ HearingDevicesTileDataInteractor$tileData$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HearingDevicesTileDataInteractor hearingDevicesTileDataInteractor = this.f$0;
        ((BluetoothControllerImpl) hearingDevicesTileDataInteractor.bluetoothController).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
