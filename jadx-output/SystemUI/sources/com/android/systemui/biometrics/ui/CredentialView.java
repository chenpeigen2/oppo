package com.android.systemui.biometrics.ui;

import android.hardware.face.FaceSensorPropertiesInternal;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import com.android.systemui.biometrics.AuthPanelController;
import com.android.systemui.biometrics.plugins.AuthContextPlugins;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface CredentialView {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Host {
        void onCredentialAttemptsRemaining(int i, String str);

        void onCredentialMatched(byte[] bArr, boolean z);
    }

    void init(CredentialViewModel credentialViewModel, Host host, AuthPanelController authPanelController, boolean z, Spaghetti.Callback callback, AuthContextPlugins authContextPlugins, boolean z2);

    default void setSensorProperties(FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal, FaceSensorPropertiesInternal faceSensorPropertiesInternal) {
    }
}
