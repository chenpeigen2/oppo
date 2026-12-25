package com.android.systemui.qs.tiles;

import android.hardware.SensorPrivacyManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RotationLockTile$$ExternalSyntheticLambda0 implements SensorPrivacyManager.OnSensorPrivacyChangedListener {
    public /* synthetic */ RotationLockTile f$0;

    public final void onSensorPrivacyChanged(int i, boolean z) {
        this.f$0.refreshState(null);
    }
}
