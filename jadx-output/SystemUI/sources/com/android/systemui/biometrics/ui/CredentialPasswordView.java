package com.android.systemui.biometrics.ui;

import android.content.Context;
import android.graphics.Insets;
import android.hardware.face.FaceSensorPropertiesInternal;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthPanelController;
import com.android.systemui.biometrics.plugins.AuthContextPlugins;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.binder.CredentialViewBinder;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CredentialPasswordView extends LinearLayout implements CredentialView, View.OnApplyWindowInsetsListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final Lazy accessibilityManager$delegate;

    public CredentialPasswordView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        CredentialPasswordView$$ExternalSyntheticLambda0 credentialPasswordView$$ExternalSyntheticLambda0 = new CredentialPasswordView$$ExternalSyntheticLambda0();
        credentialPasswordView$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        this.accessibilityManager$delegate = LazyKt__LazyJVMKt.lazy(credentialPasswordView$$ExternalSyntheticLambda0);
    }

    private final AccessibilityManager getAccessibilityManager() {
        return (AccessibilityManager) this.accessibilityManager$delegate.getValue();
    }

    @Override // com.android.systemui.biometrics.ui.CredentialView
    public void init(CredentialViewModel credentialViewModel, CredentialView.Host host, AuthPanelController authPanelController, boolean z, Spaghetti.Callback callback, AuthContextPlugins authContextPlugins, boolean z2) {
        CredentialViewBinder.bind(this, host, credentialViewModel, authPanelController, z, callback, null, 3000L, true);
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        TextView textView;
        Insets insets = windowInsets.getInsets(WindowInsets.Type.statusBars());
        Insets insets2 = windowInsets.getInsets(WindowInsets.Type.displayCutout());
        Insets insets3 = windowInsets.getInsets(WindowInsets.Type.ime());
        Insets insets4 = windowInsets.getInsets(WindowInsets.Type.navigationBars());
        if (insets3.bottom != 0 && (textView = (TextView) findViewById(R.id.title)) != null) {
            textView.setSingleLine(false);
            textView.setEllipsize(null);
            textView.setSelected(false);
        }
        int i = insets2.left;
        int i2 = insets.top;
        int i3 = insets2.top;
        if (i2 < i3) {
            i2 = i3;
        }
        int i4 = insets2.right;
        int i5 = insets3.bottom;
        if (i5 == 0) {
            i5 = insets4.bottom;
        }
        setPadding(i, i2, i4, i5);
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
