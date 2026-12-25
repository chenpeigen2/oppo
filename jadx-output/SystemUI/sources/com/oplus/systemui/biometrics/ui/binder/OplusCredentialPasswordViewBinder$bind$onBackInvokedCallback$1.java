package com.oplus.systemui.biometrics.ui.binder;

import android.window.OnBackInvokedCallback;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.ui.CredentialView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCredentialPasswordViewBinder$bind$onBackInvokedCallback$1 implements OnBackInvokedCallback {
    public /* synthetic */ CredentialView.Host $host;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        ((AuthContainerView) this.$host).onCredentialAborted();
    }
}
