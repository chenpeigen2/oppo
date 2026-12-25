package com.android.systemui.screenshot.scroll;

import android.util.Log;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.screenshot.ScreenshotEvent;
import com.android.systemui.screenshot.scroll.ScrollCaptureClient;
import com.android.systemui.screenshot.scroll.ScrollCaptureController;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScrollCaptureController$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScrollCaptureController f$0;

    public /* synthetic */ ScrollCaptureController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ScrollCaptureController scrollCaptureController = this.f$0;
        switch (i) {
            case 0:
                scrollCaptureController.mCancelled = true;
                CallbackToFutureAdapter.SafeFuture safeFuture = scrollCaptureController.mSessionFuture;
                if (safeFuture != null) {
                    safeFuture.cancel(true);
                }
                ListenableFuture listenableFuture = scrollCaptureController.mTileFuture;
                if (listenableFuture != null) {
                    listenableFuture.cancel(true);
                }
                ScrollCaptureClient.Session session = scrollCaptureController.mSession;
                if (session != null) {
                    session.end();
                }
                scrollCaptureController.mEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_FAILURE, 0, scrollCaptureController.mWindowOwner);
                break;
            case 1:
                scrollCaptureController.getClass();
                try {
                    scrollCaptureController.mSession = (ScrollCaptureClient.Session) scrollCaptureController.mSessionFuture.get();
                    scrollCaptureController.mEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_STARTED, 0, scrollCaptureController.mWindowOwner);
                    scrollCaptureController.requestNextTile(0);
                    break;
                } catch (InterruptedException | ExecutionException e) {
                    Log.e("Screenshot", "session start failed!");
                    CallbackToFutureAdapter.Completer completer = scrollCaptureController.mCaptureCompleter;
                    if (completer != null) {
                        completer.setException(e);
                    }
                    scrollCaptureController.mEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_FAILURE, 0, scrollCaptureController.mWindowOwner);
                    return;
                }
            case 2:
                try {
                    scrollCaptureController.onCaptureResult((ScrollCaptureClient.CaptureResult) scrollCaptureController.mTileFuture.get());
                    break;
                } catch (InterruptedException | ExecutionException e2) {
                    Log.e("Screenshot", "requestTile failed!", e2);
                    CallbackToFutureAdapter.Completer completer2 = scrollCaptureController.mCaptureCompleter;
                    if (completer2 != null) {
                        completer2.setException(e2);
                        return;
                    }
                    return;
                } catch (CancellationException unused) {
                    Log.e("Screenshot", "requestTile cancelled");
                    return;
                }
            default:
                CallbackToFutureAdapter.Completer completer3 = scrollCaptureController.mCaptureCompleter;
                if (completer3 != null) {
                    ScrollCaptureClient.Session session2 = scrollCaptureController.mSession;
                    ImageTileSet imageTileSet = scrollCaptureController.mImageTileSet;
                    ScrollCaptureController.LongScreenshot longScreenshot = new ScrollCaptureController.LongScreenshot();
                    longScreenshot.mSession = session2;
                    longScreenshot.mImageTileSet = imageTileSet;
                    VarHandle.storeStoreFence();
                    completer3.set(longScreenshot);
                    break;
                }
                break;
        }
    }
}
