package com.android.systemui.back.domain.interactor;

import android.window.OnBackInvokedCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BackActionInteractor$callback$2 implements OnBackInvokedCallback {
    public /* synthetic */ BackActionInteractor this$0;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        this.this$0.onBackRequested();
    }
}
