package com.android.systemui.screenshot.scroll;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.IBinder;
import android.util.Log;
import android.view.ScrollCaptureResponse;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.screenshot.scroll.ScrollCaptureController;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScrollCaptureExecutor {
    private static final Companion Companion = new Companion();
    private static final String TAG = "ScrollCaptureExecutor";
    public final boolean isLowRamDevice;
    private ListenableFuture lastScrollCaptureRequest;
    private ScrollCaptureResponse lastScrollCaptureResponse;
    private final UiEventLogger logger;
    private ListenableFuture longScreenshotFuture;
    private final LongScreenshotData longScreenshotHolder;
    private final Executor mainExecutor;
    private final ScrollCaptureClient scrollCaptureClient;
    private final ScrollCaptureController scrollCaptureController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ScrollTransitionReady {
        void onTransitionReady(Rect rect, Runnable runnable, ScrollCaptureController.LongScreenshot longScreenshot);
    }

    public ScrollCaptureExecutor(ActivityManager activityManager, ScrollCaptureClient scrollCaptureClient, ScrollCaptureController scrollCaptureController, LongScreenshotData longScreenshotData, UiEventLogger uiEventLogger, Executor executor) {
        this.scrollCaptureClient = scrollCaptureClient;
        this.scrollCaptureController = scrollCaptureController;
        this.longScreenshotHolder = longScreenshotData;
        this.logger = uiEventLogger;
        this.mainExecutor = executor;
        this.isLowRamDevice = activityManager.isLowRamDevice();
    }

    public static final ScrollCaptureResponse access$onScrollCaptureResponseReady(ScrollCaptureExecutor scrollCaptureExecutor, CallbackToFutureAdapter.SafeFuture safeFuture) throws ExecutionException, InterruptedException {
        try {
            ScrollCaptureResponse scrollCaptureResponse = scrollCaptureExecutor.lastScrollCaptureResponse;
            if (scrollCaptureResponse != null) {
                scrollCaptureResponse.close();
            }
            scrollCaptureExecutor.lastScrollCaptureResponse = null;
        } catch (InterruptedException e) {
            Log.e(TAG, "requestScrollCapture interrupted", e);
        } catch (ExecutionException e2) {
            Log.e(TAG, "requestScrollCapture failed", e2);
        }
        if (safeFuture.isCancelled()) {
            return null;
        }
        Object obj = safeFuture.get();
        scrollCaptureExecutor.lastScrollCaptureResponse = (ScrollCaptureResponse) obj;
        ScrollCaptureResponse scrollCaptureResponse2 = (ScrollCaptureResponse) obj;
        if (scrollCaptureResponse2.isConnected()) {
            Log.d(TAG, "ScrollCapture: connected to window [" + scrollCaptureResponse2.getWindowTitle() + "]");
            return scrollCaptureResponse2;
        }
        Log.d(TAG, "ScrollCapture: " + scrollCaptureResponse2.getDescription() + " [" + scrollCaptureResponse2.getWindowTitle() + "]");
        return null;
    }

    public final void close() {
        ListenableFuture listenableFuture = this.lastScrollCaptureRequest;
        if (listenableFuture != null) {
            listenableFuture.cancel(true);
        }
        this.lastScrollCaptureRequest = null;
        ScrollCaptureResponse scrollCaptureResponse = this.lastScrollCaptureResponse;
        if (scrollCaptureResponse != null) {
            scrollCaptureResponse.close();
        }
        this.lastScrollCaptureResponse = null;
        ListenableFuture listenableFuture2 = this.longScreenshotFuture;
        if (listenableFuture2 != null) {
            listenableFuture2.cancel(true);
        }
    }

    public final void executeBatchScrollCapture(ScrollCaptureResponse scrollCaptureResponse, Runnable runnable, Runnable runnable2, ScrollTransitionReady scrollTransitionReady) {
        this.lastScrollCaptureResponse = null;
        ListenableFuture listenableFuture = this.longScreenshotFuture;
        if (listenableFuture != null) {
            listenableFuture.cancel(true);
        }
        ScrollCaptureController scrollCaptureController = this.scrollCaptureController;
        scrollCaptureController.mCancelled = false;
        ScrollCaptureController$$ExternalSyntheticLambda0 scrollCaptureController$$ExternalSyntheticLambda0 = new ScrollCaptureController$$ExternalSyntheticLambda0();
        scrollCaptureController$$ExternalSyntheticLambda0.f$0 = scrollCaptureController;
        scrollCaptureController$$ExternalSyntheticLambda0.f$1 = scrollCaptureResponse;
        VarHandle.storeStoreFence();
        CallbackToFutureAdapter.SafeFuture future = CallbackToFutureAdapter.getFuture(scrollCaptureController$$ExternalSyntheticLambda0);
        ScrollCaptureExecutor$executeBatchScrollCapture$1$1 scrollCaptureExecutor$executeBatchScrollCapture$1$1 = new ScrollCaptureExecutor$executeBatchScrollCapture$1$1();
        scrollCaptureExecutor$executeBatchScrollCapture$1$1.this$0 = this;
        scrollCaptureExecutor$executeBatchScrollCapture$1$1.$this_apply = future;
        scrollCaptureExecutor$executeBatchScrollCapture$1$1.$onFailure = runnable2;
        scrollCaptureExecutor$executeBatchScrollCapture$1$1.$response = scrollCaptureResponse;
        scrollCaptureExecutor$executeBatchScrollCapture$1$1.$onCaptureComplete = runnable;
        scrollCaptureExecutor$executeBatchScrollCapture$1$1.$transition = scrollTransitionReady;
        VarHandle.storeStoreFence();
        future.delegate.addListener(this.mainExecutor, scrollCaptureExecutor$executeBatchScrollCapture$1$1);
        this.longScreenshotFuture = future;
    }

    public final void requestScrollCapture(int i, IBinder iBinder, Function1 function1) {
        if (this.isLowRamDevice) {
            Log.d(TAG, "Long screenshots not supported on this device");
            return;
        }
        this.scrollCaptureClient.setHostWindowToken(iBinder);
        ListenableFuture listenableFuture = this.lastScrollCaptureRequest;
        if (listenableFuture != null) {
            listenableFuture.cancel(true);
        }
        ScrollCaptureClient scrollCaptureClient = this.scrollCaptureClient;
        scrollCaptureClient.getClass();
        ScrollCaptureClient$$ExternalSyntheticLambda0 scrollCaptureClient$$ExternalSyntheticLambda0 = new ScrollCaptureClient$$ExternalSyntheticLambda0();
        scrollCaptureClient$$ExternalSyntheticLambda0.f$0 = scrollCaptureClient;
        scrollCaptureClient$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        CallbackToFutureAdapter.SafeFuture future = CallbackToFutureAdapter.getFuture(scrollCaptureClient$$ExternalSyntheticLambda0);
        ScrollCaptureExecutor$requestScrollCapture$scrollRequest$1$1 scrollCaptureExecutor$requestScrollCapture$scrollRequest$1$1 = new ScrollCaptureExecutor$requestScrollCapture$scrollRequest$1$1();
        scrollCaptureExecutor$requestScrollCapture$scrollRequest$1$1.this$0 = this;
        scrollCaptureExecutor$requestScrollCapture$scrollRequest$1$1.$this_apply = future;
        scrollCaptureExecutor$requestScrollCapture$scrollRequest$1$1.$callback = function1;
        VarHandle.storeStoreFence();
        future.delegate.addListener(this.mainExecutor, scrollCaptureExecutor$requestScrollCapture$scrollRequest$1$1);
        this.lastScrollCaptureRequest = future;
    }
}
