package com.oplus.systemui.biometrics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.android.systemui.R;
import com.coui.appcompat.tintimageview.COUITintUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusAuthBiometricFaceView extends OplusAuthBiometricView {
    public IconController mIconController;
    public boolean mIsNightMode;
    public boolean mNeedSetListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IconController {
        public OplusAuthBiometricFaceView mContainer;
    }

    public OplusAuthBiometricFaceView(Context context) {
        this(context, null);
    }

    @Override // com.oplus.systemui.biometrics.OplusAuthBiometricView
    public int getDelayAfterAuthenticatedDurationMs() {
        return 500;
    }

    public IconController getIconController() {
        if (this.mIconController == null) {
            IconController iconController = new IconController();
            iconController.mContainer = this;
            this.mIconController = iconController;
        }
        return this.mIconController;
    }

    @Override // com.oplus.systemui.biometrics.OplusAuthBiometricView
    public int getStateForAfterError() {
        return 0;
    }

    @Override // com.oplus.systemui.biometrics.OplusAuthBiometricView
    public final void handleResetAfterError() {
    }

    @Override // com.oplus.systemui.biometrics.OplusAuthBiometricView
    public final void handleResetAfterHelp() {
    }

    @Override // com.oplus.systemui.biometrics.OplusAuthBiometricView, com.android.systemui.biometrics.ParentAuthBiometricView, com.android.systemui.biometrics.AuthBiometricViewAdapter
    public final void onAuthenticationFailed(int i, String str) throws Resources.NotFoundException {
        if (getSize() == 2) {
            this.mTryAgainButton.setVisibility(0);
        }
        super.onAuthenticationFailed(i, str);
    }

    @Override // com.oplus.systemui.biometrics.OplusAuthBiometricView, android.view.View
    public final void onFinishInflate() throws Resources.NotFoundException {
        super.onFinishInflate();
        boolean zIsNightMode = isNightMode();
        this.mIsNightMode = zIsNightMode;
        ImageView imageView = this.mIconView;
        if (zIsNightMode) {
            Drawable drawable = getResources().getDrawable(R.drawable.faceunlock_detecting_anim_0);
            COUITintUtil.tintDrawable(-1, drawable);
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageDrawable(getResources().getDrawable(R.drawable.faceunlock_detecting_anim_0));
        }
        ImageView imageView2 = this.mIconView;
        OplusAuthBiometricFaceView$$ExternalSyntheticLambda0 oplusAuthBiometricFaceView$$ExternalSyntheticLambda0 = new OplusAuthBiometricFaceView$$ExternalSyntheticLambda0();
        oplusAuthBiometricFaceView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        imageView2.setOnClickListener(oplusAuthBiometricFaceView$$ExternalSyntheticLambda0);
    }

    @Override // com.oplus.systemui.biometrics.OplusAuthBiometricView, com.android.systemui.biometrics.ParentAuthBiometricView, com.android.systemui.biometrics.AuthBiometricViewAdapter
    public final void restoreState(Bundle bundle) {
        this.mSavedState = bundle;
        if (bundle == null || bundle.getInt("state", -1) != 0) {
            return;
        }
        this.mSavedState.putInt("state", 4);
    }

    @Override // com.oplus.systemui.biometrics.OplusAuthBiometricView
    public final boolean supportsSmallDialog() {
        return true;
    }

    @Override // com.oplus.systemui.biometrics.OplusAuthBiometricView
    public final void updateState(int i) {
        IconController iconController = getIconController();
        int i2 = this.mState;
        OplusAuthBiometricFaceView oplusAuthBiometricFaceView = iconController.mContainer;
        if (i2 != 5 && i == 2) {
            oplusAuthBiometricFaceView.mIconView.setImageDrawable(oplusAuthBiometricFaceView.getResources().getDrawable(oplusAuthBiometricFaceView.mIsNightMode ? R.drawable.oplus_biometric_face_white_pending : R.drawable.oplus_biometric_face_pending));
            AnimationDrawable animationDrawable = (AnimationDrawable) oplusAuthBiometricFaceView.mIconView.getDrawable();
            if (animationDrawable != null) {
                animationDrawable.start();
            }
        } else if (i == 4) {
            oplusAuthBiometricFaceView.mIconView.setImageDrawable(oplusAuthBiometricFaceView.getResources().getDrawable(oplusAuthBiometricFaceView.mIsNightMode ? R.drawable.oplus_biometric_face_error_white : R.drawable.oplus_biometric_face_error_black));
            oplusAuthBiometricFaceView.mNeedSetListener = true;
        } else {
            int i3 = R.drawable.oplus_biometric_face_scan_000;
            if (i == 6) {
                ImageView imageView = oplusAuthBiometricFaceView.mIconView;
                Resources resources = oplusAuthBiometricFaceView.getResources();
                if (oplusAuthBiometricFaceView.mIsNightMode) {
                    i3 = R.drawable.oplus_biometric_face_scan_white_000;
                }
                imageView.setImageDrawable(resources.getDrawable(i3));
            } else if (i == 5) {
                ImageView imageView2 = oplusAuthBiometricFaceView.mIconView;
                Resources resources2 = oplusAuthBiometricFaceView.getResources();
                if (oplusAuthBiometricFaceView.mIsNightMode) {
                    i3 = R.drawable.oplus_biometric_face_scan_white_000;
                }
                imageView2.setImageDrawable(resources2.getDrawable(i3));
            }
        }
        super.updateState(i);
    }

    public OplusAuthBiometricFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
