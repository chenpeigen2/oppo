package com.oplus.systemui.biometrics;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusAuthBiometricFingerprintAndFaceView extends OplusAuthBiometricFingerprintView {
    public OplusAuthBiometricFingerprintAndFaceView(Context context) {
        this(context, null);
    }

    @Override // com.oplus.systemui.biometrics.OplusAuthBiometricView
    public int getConfirmationPrompt() {
        return R.string.oplus_biometric_dialog_continue_with_face;
    }

    @Override // com.oplus.systemui.biometrics.OplusAuthBiometricView
    public final boolean ignoreUnsuccessfulEventsFrom(int i) {
        return i == 8;
    }

    @Override // com.oplus.systemui.biometrics.OplusAuthBiometricFingerprintView, com.oplus.systemui.biometrics.OplusAuthBiometricView
    public final void updateState(int i) {
        super.updateState(i);
        if (i == 5) {
            this.mConfirmButton.setEnabled(true);
            this.mConfirmButton.setVisibility(0);
            this.mConfirmButton.setText(((LinearLayout) this).mContext.getString(R.string.oplus_biometric_dialog_continue));
        }
    }

    public OplusAuthBiometricFingerprintAndFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
