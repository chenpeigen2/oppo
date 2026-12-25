package com.android.systemui.statusbar.policy;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RemoteInputViewControllerImpl$onFocusChangeListener$1 implements View.OnFocusChangeListener {
    public /* synthetic */ RemoteInputViewControllerImpl this$0;

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        this.this$0.remoteInputQuickSettingsDisabler.setRemoteInputActive(z);
    }
}
