package com.android.systemui.statusbar.phone;

import android.content.res.Resources;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TapAgainViewController$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ TapAgainViewController f$0;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        TapAgainViewController tapAgainViewController = this.f$0;
        tapAgainViewController.mHideCanceler = null;
        ((TapAgainView) tapAgainViewController.mView).animateOut();
    }
}
