package androidx.window.layout.adapter.sidecar;

import androidx.window.layout.WindowLayoutInfo;
import androidx.window.layout.adapter.sidecar.SidecarWindowBackend;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SidecarWindowBackend$WindowLayoutChangeCallbackWrapper$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SidecarWindowBackend.WindowLayoutChangeCallbackWrapper f$0;
    public /* synthetic */ WindowLayoutInfo f$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.callback.accept(this.f$1);
    }
}
