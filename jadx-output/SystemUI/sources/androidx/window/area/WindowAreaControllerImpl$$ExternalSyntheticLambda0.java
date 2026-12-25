package androidx.window.area;

import androidx.window.area.WindowAreaControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class WindowAreaControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ WindowAreaPresentationSessionCallback f$0;

    @Override // java.lang.Runnable
    public final void run() {
        WindowAreaPresentationSessionCallback windowAreaPresentationSessionCallback = this.f$0;
        WindowAreaControllerImpl.Companion companion = WindowAreaControllerImpl.Companion;
        windowAreaPresentationSessionCallback.onSessionEnded(new IllegalArgumentException("Invalid WindowAreaInfo token"));
    }
}
