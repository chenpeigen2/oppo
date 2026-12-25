package com.android.wm.shell.pip;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.splitscreen.SplitScreenController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipTaskOrganizer$$ExternalSyntheticLambda11 implements Consumer {
    public /* synthetic */ PipTaskOrganizer f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ WindowContainerTransaction f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.lambda$applyFinishBoundsResize$9(this.f$1, this.f$2, (SplitScreenController) obj);
    }
}
