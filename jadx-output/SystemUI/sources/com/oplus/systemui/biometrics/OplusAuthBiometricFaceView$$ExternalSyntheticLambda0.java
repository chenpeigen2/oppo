package com.oplus.systemui.biometrics;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusAuthBiometricFaceView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ OplusAuthBiometricFaceView f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OplusAuthBiometricFaceView oplusAuthBiometricFaceView = this.f$0;
        if (oplusAuthBiometricFaceView.mNeedSetListener) {
            oplusAuthBiometricFaceView.updateState(2);
            oplusAuthBiometricFaceView.mNeedSetListener = false;
        }
    }
}
