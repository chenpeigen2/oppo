package com.android.systemui.screenshot.scroll;

import android.provider.Settings;
import android.view.IScrollCaptureConnection;
import android.view.ScrollCaptureResponse;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScrollCaptureController$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ ScrollCaptureController f$0;
    public /* synthetic */ ScrollCaptureResponse f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ScrollCaptureController scrollCaptureController = this.f$0;
        ScrollCaptureResponse scrollCaptureResponse = this.f$1;
        float f = Settings.Secure.getFloat(scrollCaptureController.mContext.getContentResolver(), "screenshot.scroll_max_pages", 3.0f);
        ScrollCaptureClient scrollCaptureClient = scrollCaptureController.mClient;
        scrollCaptureClient.getClass();
        IScrollCaptureConnection connection = scrollCaptureResponse.getConnection();
        ScrollCaptureClient$$ExternalSyntheticLambda1 scrollCaptureClient$$ExternalSyntheticLambda1 = new ScrollCaptureClient$$ExternalSyntheticLambda1();
        scrollCaptureClient$$ExternalSyntheticLambda1.f$0 = scrollCaptureClient;
        scrollCaptureClient$$ExternalSyntheticLambda1.f$1 = connection;
        scrollCaptureClient$$ExternalSyntheticLambda1.f$2 = scrollCaptureResponse;
        scrollCaptureClient$$ExternalSyntheticLambda1.f$3 = f;
        VarHandle.storeStoreFence();
        CallbackToFutureAdapter.SafeFuture future = CallbackToFutureAdapter.getFuture(scrollCaptureClient$$ExternalSyntheticLambda1);
        scrollCaptureController.mSessionFuture = future;
        ScrollCaptureController$$ExternalSyntheticLambda1 scrollCaptureController$$ExternalSyntheticLambda1 = new ScrollCaptureController$$ExternalSyntheticLambda1(1);
        scrollCaptureController$$ExternalSyntheticLambda1.f$0 = scrollCaptureController;
        VarHandle.storeStoreFence();
        future.delegate.addListener(scrollCaptureController.mContext.getMainExecutor(), scrollCaptureController$$ExternalSyntheticLambda1);
    }
}
