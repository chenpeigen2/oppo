package com.oplus.systemui.qs.tiles;

import com.android.systemui.statusbar.policy.BatteryController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FlavorOneOtgTile$mCallback$1 implements BatteryController.BatteryStateChangeCallback {
    public /* synthetic */ FlavorOneOtgTile this$0;

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onBatteryLevelChanged(int i, boolean z, boolean z2) {
        this.this$0.mIsCharging = z2;
    }
}
