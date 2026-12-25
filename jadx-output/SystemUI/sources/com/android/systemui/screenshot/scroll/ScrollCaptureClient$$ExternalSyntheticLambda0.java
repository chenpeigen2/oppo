package com.android.systemui.screenshot.scroll;

import android.os.RemoteException;
import android.view.IScrollCaptureResponseListener;
import android.view.ScrollCaptureResponse;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScrollCaptureClient$$ExternalSyntheticLambda0 implements CallbackToFutureAdapter.Resolver {
    public /* synthetic */ ScrollCaptureClient f$0;
    public /* synthetic */ int f$1;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        ScrollCaptureClient scrollCaptureClient = this.f$0;
        int i = this.f$1;
        scrollCaptureClient.getClass();
        try {
            scrollCaptureClient.mWindowManagerService.requestScrollCapture(i, scrollCaptureClient.mHostWindowToken, -1, new IScrollCaptureResponseListener.Stub(scrollCaptureClient, completer) { // from class: com.android.systemui.screenshot.scroll.ScrollCaptureClient.1
                final /* synthetic */ CallbackToFutureAdapter.Completer val$completer;

                public AnonymousClass1(ScrollCaptureClient scrollCaptureClient2, CallbackToFutureAdapter.Completer completer2) {
                    this.val$completer = completer2;
                }

                public void onScrollCaptureResponse(ScrollCaptureResponse scrollCaptureResponse) {
                    this.val$completer.set(scrollCaptureResponse);
                }
            });
        } catch (RemoteException e) {
            completer2.setException(e);
        }
        return ActionsConstraints$$ExternalSyntheticOutline0.m(i, "ScrollCaptureClient#request(displayId=", ", taskId=-1)");
    }
}
