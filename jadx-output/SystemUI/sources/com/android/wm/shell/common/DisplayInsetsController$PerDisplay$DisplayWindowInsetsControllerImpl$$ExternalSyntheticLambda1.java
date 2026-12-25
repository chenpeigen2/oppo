package com.android.wm.shell.common;

import android.view.inputmethod.ImeTracker;
import com.android.wm.shell.common.DisplayInsetsController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ DisplayInsetsController.PerDisplay.DisplayWindowInsetsControllerImpl f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ ImeTracker.Token f$2;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.lambda$setImeInputTargetRequestedVisibility$5(this.f$1, this.f$2);
    }
}
