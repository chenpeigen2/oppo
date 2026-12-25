package com.android.wm.shell.common;

import android.view.IDisplayChangeWindowCallback;
import android.window.DisplayAreaInfo;
import com.android.wm.shell.common.DisplayChangeController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DisplayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DisplayChangeController.DisplayChangeWindowControllerImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ DisplayAreaInfo f$4;
    public /* synthetic */ IDisplayChangeWindowCallback f$5;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.lambda$onDisplayChange$0(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5);
    }
}
