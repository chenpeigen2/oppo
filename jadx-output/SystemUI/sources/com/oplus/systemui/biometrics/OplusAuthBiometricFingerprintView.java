package com.oplus.systemui.biometrics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.android.systemui.R;
import com.coui.appcompat.tintimageview.COUITintUtil;
import com.oplusos.systemui.common.feature.FeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusAuthBiometricFingerprintView extends OplusAuthBiometricView {
    public OplusAuthBiometricFingerprintView(Context context) {
        this(context, null);
    }

    @Override // com.oplus.systemui.biometrics.OplusAuthBiometricView
    public int getDelayAfterAuthenticatedDurationMs() {
        return 0;
    }

    @Override // com.oplus.systemui.biometrics.OplusAuthBiometricView
    public int getStateForAfterError() {
        return 2;
    }

    @Override // com.oplus.systemui.biometrics.OplusAuthBiometricView
    public final void handleResetAfterError() {
        updateState(4);
    }

    @Override // com.oplus.systemui.biometrics.OplusAuthBiometricView
    public final void handleResetAfterHelp() {
        updateState(3);
    }

    @Override // com.oplus.systemui.biometrics.OplusAuthBiometricView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws Resources.NotFoundException {
        super.onAttachedToWindow();
        FeatureOption.INSTANCE.getClass();
        int i = FeatureOption.isFoldDevice() ? R.drawable.side_fp_tip_icon : R.drawable.oplus_biometric_fingerprint_bg;
        boolean zIsNightMode = isNightMode();
        ImageView imageView = this.mIconView;
        if (!zIsNightMode) {
            imageView.setImageDrawable(getResources().getDrawable(i));
            return;
        }
        Drawable drawable = getResources().getDrawable(i);
        COUITintUtil.tintDrawable(-1, drawable);
        imageView.setImageDrawable(drawable);
    }

    @Override // com.oplus.systemui.biometrics.OplusAuthBiometricView
    public final boolean supportsSmallDialog() {
        return false;
    }

    @Override // com.oplus.systemui.biometrics.OplusAuthBiometricView
    public void updateState(int i) {
        if ((this instanceof OplusAuthBiometricFingerprintAndFaceView) && i == 5) {
            ImageView imageView = this.mIconView;
            Drawable drawable = getResources().getDrawable(R.drawable.padlock_unlock_anim_9);
            COUITintUtil.tintDrawable(isNightMode() ? -1 : -7829368, drawable);
            imageView.setImageDrawable(drawable);
        }
        super.updateState(i);
    }

    public OplusAuthBiometricFingerprintView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
