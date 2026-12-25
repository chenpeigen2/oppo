package com.oplus.systemui.biometrics.finger.sidefps;

import android.hardware.fingerprint.OplusFingerprintManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OtherFpControl$fpInputCallback$1 implements OplusFingerprintManager.FingerprintInputCallback {
    public /* synthetic */ OtherFpControl this$0;

    public final void onTouchDown() {
        this.this$0.onFpTouch(true);
    }

    public final void onTouchUp() {
        this.this$0.onFpTouch(false);
    }
}
