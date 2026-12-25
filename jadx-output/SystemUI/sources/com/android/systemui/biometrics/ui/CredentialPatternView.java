package com.android.systemui.biometrics.ui;

import android.content.Context;
import android.graphics.Insets;
import android.hardware.face.FaceSensorPropertiesInternal;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowInsets;
import android.widget.LinearLayout;
import com.android.systemui.biometrics.AuthPanelController;
import com.android.systemui.biometrics.plugins.AuthContextPlugins;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.binder.CredentialViewBinder;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CredentialPatternView extends LinearLayout implements CredentialView, View.OnApplyWindowInsetsListener {
    public CredentialPatternView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.android.systemui.biometrics.ui.CredentialView
    public void init(CredentialViewModel credentialViewModel, CredentialView.Host host, AuthPanelController authPanelController, boolean z, Spaghetti.Callback callback, AuthContextPlugins authContextPlugins, boolean z2) {
        CredentialViewBinder.bind(this, host, credentialViewModel, authPanelController, z, callback, null, 3000L, true);
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Insets insets = windowInsets.getInsets(WindowInsets.Type.statusBars());
        Insets insets2 = windowInsets.getInsets(WindowInsets.Type.displayCutout());
        Insets insets3 = windowInsets.getInsets(WindowInsets.Type.navigationBars());
        int i = insets2.left;
        int i2 = insets.top;
        int i3 = insets2.top;
        if (i2 < i3) {
            i2 = i3;
        }
        setPadding(i, i2, insets2.right, insets3.bottom);
        return WindowInsets.CONSUMED;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setOnApplyWindowInsetsListener(this);
    }

    @Override // com.android.systemui.biometrics.ui.CredentialView
    public /* bridge */ /* synthetic */ void setSensorProperties(FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal, FaceSensorPropertiesInternal faceSensorPropertiesInternal) {
        super.setSensorProperties(fingerprintSensorPropertiesInternal, faceSensorPropertiesInternal);
    }
}
