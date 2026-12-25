package com.android.systemui.screenshot.scroll;

import android.view.ScrollCaptureResponse;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.ResolvableFuture;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScrollCaptureController$$ExternalSyntheticLambda0 implements CallbackToFutureAdapter.Resolver {
    public /* synthetic */ ScrollCaptureController f$0;
    public /* synthetic */ ScrollCaptureResponse f$1;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        ScrollCaptureController scrollCaptureController = this.f$0;
        ScrollCaptureResponse scrollCaptureResponse = this.f$1;
        scrollCaptureController.mCaptureCompleter = completer;
        scrollCaptureController.mWindowOwner = scrollCaptureResponse.getPackageName();
        CallbackToFutureAdapter.Completer completer2 = scrollCaptureController.mCaptureCompleter;
        ScrollCaptureController$$ExternalSyntheticLambda1 scrollCaptureController$$ExternalSyntheticLambda1 = new ScrollCaptureController$$ExternalSyntheticLambda1(0);
        scrollCaptureController$$ExternalSyntheticLambda1.f$0 = scrollCaptureController;
        VarHandle.storeStoreFence();
        Executor executor = scrollCaptureController.mBgExecutor;
        ResolvableFuture resolvableFuture = completer2.cancellationFuture;
        if (resolvableFuture != null) {
            resolvableFuture.addListener(executor, scrollCaptureController$$ExternalSyntheticLambda1);
        }
        Executor executor2 = scrollCaptureController.mBgExecutor;
        ScrollCaptureController$$ExternalSyntheticLambda2 scrollCaptureController$$ExternalSyntheticLambda2 = new ScrollCaptureController$$ExternalSyntheticLambda2();
        scrollCaptureController$$ExternalSyntheticLambda2.f$0 = scrollCaptureController;
        scrollCaptureController$$ExternalSyntheticLambda2.f$1 = scrollCaptureResponse;
        VarHandle.storeStoreFence();
        executor2.execute(scrollCaptureController$$ExternalSyntheticLambda2);
        return "<batch scroll capture>";
    }
}
