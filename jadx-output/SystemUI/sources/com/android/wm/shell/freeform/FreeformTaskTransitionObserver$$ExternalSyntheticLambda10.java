package com.android.wm.shell.freeform;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FreeformTaskTransitionObserver$$ExternalSyntheticLambda10 implements Consumer {
    public /* synthetic */ IBinder f$0;
    public /* synthetic */ TransitionInfo f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;
    public /* synthetic */ SurfaceControl.Transaction f$3;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((DesktopInOrderTransitionObserver) obj).onTransitionReady(this.f$0, this.f$1, this.f$2, this.f$3);
    }
}
