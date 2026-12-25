package com.android.systemui.dreams.callbacks;

import android.util.Log;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.shared.condition.Monitor;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class DreamStatusBarStateCallback implements Monitor.Callback {
    public final SysuiStatusBarStateController mStateController;

    public DreamStatusBarStateCallback(SysuiStatusBarStateController sysuiStatusBarStateController) {
        this.mStateController = sysuiStatusBarStateController;
    }

    @Override // com.android.systemui.shared.condition.Monitor.Callback
    public /* bridge */ /* synthetic */ ArrayList getConditions() {
        return super.getConditions();
    }

    @Override // com.android.systemui.shared.condition.Monitor.Callback
    public final void onConditionsChanged(boolean z) {
        if (Log.isLoggable("DreamStatusBarCallback", 3)) {
            BluetoothUtils$$ExternalSyntheticOutline0.m("onConditionChanged:", "DreamStatusBarCallback", z);
        }
        this.mStateController.setIsDreaming(z);
    }
}
