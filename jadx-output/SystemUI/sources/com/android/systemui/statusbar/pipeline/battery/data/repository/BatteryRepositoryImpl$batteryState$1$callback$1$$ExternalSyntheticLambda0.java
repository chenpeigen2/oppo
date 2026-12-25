package com.android.systemui.statusbar.pipeline.battery.data.repository;

import com.heytap.accessory.constant.AFConstants;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BatteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return BatteryCallbackState.copy$default((BatteryCallbackState) obj, null, false, false, false, this.f$0, 63);
            case 1:
                return BatteryCallbackState.copy$default((BatteryCallbackState) obj, null, false, this.f$0, false, false, AFConstants.ACTION_DEVICE_HANDLE_RECONNECT_INTENT);
            case 2:
                return this.f$0 ? new BatteryCallbackState(95) : BatteryCallbackState.copy$default((BatteryCallbackState) obj, null, false, false, false, false, 95);
            default:
                return BatteryCallbackState.copy$default((BatteryCallbackState) obj, null, false, false, this.f$0, false, AFConstants.ACTION_DEVICE_ERROR);
        }
    }
}
