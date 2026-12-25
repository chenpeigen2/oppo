package com.oplus.systemui.subdisplay.biometrics.ui;

import android.content.Context;
import android.hardware.face.FaceSensorPropertiesInternal;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthPanelController;
import com.android.systemui.biometrics.plugins.AuthContextPlugins;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialContinueViewBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubCredentialContinueView extends LinearLayout implements CredentialView {
    private FaceSensorPropertiesInternal faceProperties;
    private FingerprintSensorPropertiesInternal fpProperties;
    private COUITextView title;

    public OplusSubCredentialContinueView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private final String getTipText() {
        FaceSensorPropertiesInternal faceSensorPropertiesInternal = this.faceProperties;
        return (faceSensorPropertiesInternal == null || this.fpProperties == null) ? this.fpProperties != null ? getContext().getString(R.string.keyguard_fingerprint_lockout) : faceSensorPropertiesInternal != null ? getContext().getString(R.string.keyguard_face_lockout) : getContext().getString(R.string.keyguard_unlock_with_password) : getContext().getString(R.string.keyguard_fingerprint_face_lockout);
    }

    @Override // com.android.systemui.biometrics.ui.CredentialView
    public void init(CredentialViewModel credentialViewModel, CredentialView.Host host, AuthPanelController authPanelController, boolean z, Spaghetti.Callback callback, AuthContextPlugins authContextPlugins, boolean z2) {
        OplusSubCredentialContinueViewBinder.INSTANCE.bind(this, host, credentialViewModel);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        this.title = (COUITextView) findViewById(R.id.tv_title);
        super.onFinishInflate();
    }

    @Override // com.android.systemui.biometrics.ui.CredentialView
    public void setSensorProperties(FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal, FaceSensorPropertiesInternal faceSensorPropertiesInternal) {
        this.fpProperties = fingerprintSensorPropertiesInternal;
        this.faceProperties = faceSensorPropertiesInternal;
        COUITextView cOUITextView = this.title;
        if (cOUITextView != null) {
            cOUITextView.setText(getTipText());
        }
    }
}
