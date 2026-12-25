package com.android.wm.shell.startingsurface;

import com.android.wm.shell.startingsurface.StartingWindowController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ StartingWindowController.IStartingWindowImpl f$0;
    public /* synthetic */ IStartingWindowListener f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.lambda$setStartingWindowListener$4(this.f$1, (StartingWindowController) obj);
    }
}
