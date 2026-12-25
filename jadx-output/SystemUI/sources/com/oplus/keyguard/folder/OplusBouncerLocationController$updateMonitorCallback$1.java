package com.oplus.keyguard.folder;

import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBouncerLocationController$updateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusBouncerLocationController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardBouncerStateChanged(boolean z) {
        OplusBouncerLocationController oplusBouncerLocationController = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", KeyguardVFXController$$ExternalSyntheticOutline0.m("onKeyguardBouncerChanged shown:", oplusBouncerLocationController.bouncerState, ",mBouncerState:", "OplusBouncerLocationController-->", z));
        }
        oplusBouncerLocationController.isBouncerShow = z;
        if (z) {
            oplusBouncerLocationController.updateBouncerPosition(false);
            oplusBouncerLocationController.updateButtonAlpha();
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onResolutionChanged() {
        OplusBouncerLocationController oplusBouncerLocationController = this.this$0;
        if (oplusBouncerLocationController.isBouncerShow) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusBouncerLocationController-->onResolutionChanged bouncer is shown fresh location");
            }
            oplusBouncerLocationController.updateFlipperViewWidth();
            oplusBouncerLocationController.updateBouncerPosition(false);
            oplusBouncerLocationController.updateButtonAlpha();
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        OplusBouncerLocationController oplusBouncerLocationController = this.this$0;
        int bouncerLocationMode = oplusBouncerLocationController.getBouncerLocationMode();
        if (oplusBouncerLocationController.bouncerLocationMode == bouncerLocationMode) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MobileInputLogger$$ExternalSyntheticOutline0.m(bouncerLocationMode, "OplusBouncerLocationController-->", "SystemUi--Keyguard", FloatList$$ExternalSyntheticOutline0.m("onUserSwitchComplete userId:", i, oplusBouncerLocationController.bouncerState, ",mBouncerState:", ",bouncerPositionMode:"));
        }
        oplusBouncerLocationController.bouncerLocationMode = bouncerLocationMode;
        oplusBouncerLocationController.updateFlipperViewWidth();
        oplusBouncerLocationController.updateBouncerPosition(false);
        oplusBouncerLocationController.updateButtonAlpha();
    }
}
