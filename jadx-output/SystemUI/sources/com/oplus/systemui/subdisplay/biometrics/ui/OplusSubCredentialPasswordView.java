package com.oplus.systemui.subdisplay.biometrics.ui;

import android.content.Context;
import android.hardware.face.FaceSensorPropertiesInternal;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.android.systemui.biometrics.AuthPanelController;
import com.android.systemui.biometrics.plugins.AuthContextPlugins;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialViewBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubCredentialPasswordView extends LinearLayout implements CredentialView {
    public OplusSubCredentialPasswordView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.android.systemui.biometrics.ui.CredentialView
    public void init(CredentialViewModel credentialViewModel, CredentialView.Host host, AuthPanelController authPanelController, boolean z, Spaghetti.Callback callback, AuthContextPlugins authContextPlugins, boolean z2) {
        OplusSubCredentialViewBinder.bind(this, host, credentialViewModel, 3000L);
    }

    @Override // com.android.systemui.biometrics.ui.CredentialView
    public /* bridge */ /* synthetic */ void setSensorProperties(FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal, FaceSensorPropertiesInternal faceSensorPropertiesInternal) {
        super.setSensorProperties(fingerprintSensorPropertiesInternal, faceSensorPropertiesInternal);
    }
}
