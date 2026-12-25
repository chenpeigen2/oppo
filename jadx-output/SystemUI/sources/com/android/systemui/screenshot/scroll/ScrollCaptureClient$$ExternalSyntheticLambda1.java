package com.android.systemui.screenshot.scroll;

import android.os.DeadObjectException;
import android.view.IScrollCaptureConnection;
import android.view.ScrollCaptureResponse;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.screenshot.scroll.ScrollCaptureClient;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScrollCaptureClient$$ExternalSyntheticLambda1 implements CallbackToFutureAdapter.Resolver {
    public /* synthetic */ ScrollCaptureClient f$0;
    public /* synthetic */ IScrollCaptureConnection f$1;
    public /* synthetic */ ScrollCaptureResponse f$2;
    public /* synthetic */ float f$3;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        ScrollCaptureClient scrollCaptureClient = this.f$0;
        IScrollCaptureConnection iScrollCaptureConnection = this.f$1;
        ScrollCaptureResponse scrollCaptureResponse = this.f$2;
        float f = this.f$3;
        scrollCaptureClient.getClass();
        if (iScrollCaptureConnection == null || !iScrollCaptureConnection.asBinder().isBinderAlive()) {
            completer.setException(new DeadObjectException("No active connection!"));
            return "";
        }
        new ScrollCaptureClient.SessionWrapper(iScrollCaptureConnection, scrollCaptureResponse.getWindowBounds(), scrollCaptureResponse.getBoundsInWindow(), f, scrollCaptureClient.mBgExecutor, 0).start(completer);
        return "IScrollCaptureCallbacks#onCaptureStarted";
    }
}
