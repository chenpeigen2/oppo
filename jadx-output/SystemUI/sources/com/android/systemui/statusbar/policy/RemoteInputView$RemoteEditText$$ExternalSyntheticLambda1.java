package com.android.systemui.statusbar.policy;

import android.util.Log;
import android.window.OnBackInvokedCallback;
import com.android.systemui.statusbar.policy.RemoteInputView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RemoteInputView$RemoteEditText$$ExternalSyntheticLambda1 implements OnBackInvokedCallback {
    public /* synthetic */ RemoteInputView.RemoteEditText f$0;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        RemoteInputView.RemoteEditText remoteEditText = this.f$0;
        int i = RemoteInputView.RemoteEditText.$r8$clinit;
        Log.d("RemoteInput", "Predictive Back Callback dispatched");
        remoteEditText.defocusIfNeeded(true);
    }
}
