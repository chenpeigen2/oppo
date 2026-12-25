package com.android.wm.shell.pip2.phone.transition;

import android.view.SurfaceControl;
import com.android.wm.shell.splitscreen.SplitScreenController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipExpandHandler$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ SurfaceControl.Transaction f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((SplitScreenController) obj).finishEnterSplitScreen(this.f$0);
    }
}
