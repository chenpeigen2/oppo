package com.android.wm.shell.pip2.phone;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.splitscreen.SplitScreenController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipScheduler$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ PipScheduler f$0;
    public /* synthetic */ WindowContainerTransaction f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.lambda$scheduleExitPipViaExpand$1(this.f$1, (SplitScreenController) obj);
    }
}
