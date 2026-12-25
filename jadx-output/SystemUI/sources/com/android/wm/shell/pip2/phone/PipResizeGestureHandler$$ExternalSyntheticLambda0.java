package com.android.wm.shell.pip2.phone;

import com.android.wm.shell.common.pip.PipPerfHintController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipResizeGestureHandler$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ PipResizeGestureHandler f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.onHighPerfSessionTimeout((PipPerfHintController.PipHighPerfSession) obj);
    }
}
