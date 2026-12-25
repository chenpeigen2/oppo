package com.android.systemui.biometrics.ui.binder;

import android.util.Log;
import android.view.View;
import com.android.systemui.biometrics.ui.binder.Spaghetti;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BiometricViewBinder$bind$1$9$1$2$1 implements View.OnClickListener {
    public /* synthetic */ boolean $dismissOnClick;
    public /* synthetic */ Spaghetti.Callback $legacyCallback;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.$dismissOnClick) {
            this.$legacyCallback.onUserCanceled();
        } else {
            Log.w("BiometricViewBinder", "Ignoring background click");
        }
    }
}
