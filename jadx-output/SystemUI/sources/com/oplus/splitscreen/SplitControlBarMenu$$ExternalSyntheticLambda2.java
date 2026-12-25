package com.oplus.splitscreen;

import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SplitControlBarMenu$$ExternalSyntheticLambda2 implements ViewTreeObserver.OnWindowFocusChangeListener {
    public /* synthetic */ SplitControlBarMenu f$0;

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        SplitControlBarMenu splitControlBarMenu = this.f$0;
        if (z) {
            splitControlBarMenu.getClass();
        } else {
            splitControlBarMenu.hidePopupInMainThread();
        }
    }
}
