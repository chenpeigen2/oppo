package com.android.wm.shell.freeform;

import android.os.IBinder;
import com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FreeformTaskTransitionObserver$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ IBinder f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((DesktopInOrderTransitionObserver) obj).onTransitionFinished(this.f$0, this.f$1);
    }
}
