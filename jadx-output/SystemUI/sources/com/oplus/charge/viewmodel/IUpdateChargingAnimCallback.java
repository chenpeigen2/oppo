package com.oplus.charge.viewmodel;

import com.oplus.charge.model.OplusChargeInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface IUpdateChargingAnimCallback {
    void onCancel();

    void onChargingAnimChanged(OplusChargeInfo oplusChargeInfo, boolean z);

    void onPause();

    void onResume();

    void onSingleSpeedUpCharge();

    void onUpdateLevel(int i);
}
