package com.android.systemui.screenshot.scroll;

import android.view.ScrollCaptureResponse;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.screenshot.scroll.ScrollCaptureExecutor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScrollCaptureExecutor$executeBatchScrollCapture$1$1 implements Runnable {
    public /* synthetic */ Runnable $onCaptureComplete;
    public /* synthetic */ Runnable $onFailure;
    public /* synthetic */ ScrollCaptureResponse $response;
    public /* synthetic */ CallbackToFutureAdapter.SafeFuture $this_apply;
    public /* synthetic */ ScrollCaptureExecutor.ScrollTransitionReady $transition;
    public /* synthetic */ ScrollCaptureExecutor this$0;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r7 = this;
            androidx.concurrent.futures.CallbackToFutureAdapter$SafeFuture r0 = r7.$this_apply
            java.lang.Runnable r1 = r7.$onFailure
            r2 = 0
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L12
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L10
            java.lang.Object r3 = kotlin.Result.m10817constructorimpl(r3)     // Catch: java.lang.Throwable -> L10
            goto L1c
        L10:
            r3 = move-exception
            goto L14
        L12:
            r3 = move-exception
            r0 = r2
        L14:
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
            java.lang.Object r3 = kotlin.Result.m10817constructorimpl(r3)
        L1c:
            java.lang.Throwable r3 = kotlin.Result.m10818exceptionOrNullimpl(r3)
            java.lang.String r4 = "ScrollCaptureExecutor"
            if (r3 == 0) goto L2e
            java.lang.String r0 = "Caught exception"
            android.util.Log.e(r4, r0, r3)
            r1.run()
        L2c:
            r0 = r2
            goto L3c
        L2e:
            com.android.systemui.screenshot.scroll.ScrollCaptureController$LongScreenshot r0 = (com.android.systemui.screenshot.scroll.ScrollCaptureController.LongScreenshot) r0
            if (r0 == 0) goto L3c
            int r3 = r0.getHeight()
            if (r3 != 0) goto L3c
            r1.run()
            goto L2c
        L3c:
            if (r0 == 0) goto L90
            android.view.ScrollCaptureResponse r1 = r7.$response
            com.android.systemui.screenshot.scroll.ScrollCaptureExecutor r3 = r7.this$0
            java.lang.Runnable r5 = r7.$onCaptureComplete
            com.android.systemui.screenshot.scroll.ScrollCaptureExecutor$ScrollTransitionReady r7 = r7.$transition
            android.graphics.Rect r6 = r1.getBoundsInWindow()
            if (r6 == 0) goto L54
            int r2 = r6.height()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L54:
            if (r2 == 0) goto L60
            int r2 = r2.intValue()
            int r6 = r0.getHeight()
            if (r2 < r6) goto L73
        L60:
            java.lang.String r2 = "Long screenshot fits the view port"
            android.util.Log.w(r4, r2)
            com.android.internal.logging.UiEventLogger r2 = com.android.systemui.screenshot.scroll.ScrollCaptureExecutor.access$getLogger$p(r3)
            com.android.systemui.screenshot.ScreenshotEvent r4 = com.android.systemui.screenshot.ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_FITS_VIEWPORT
            r6 = 0
            java.lang.String r1 = r1.getPackageName()
            r2.log(r4, r6, r1)
        L73:
            com.android.systemui.screenshot.scroll.LongScreenshotData r1 = com.android.systemui.screenshot.scroll.ScrollCaptureExecutor.access$getLongScreenshotHolder$p(r3)
            r1.setLongScreenshot(r0)
            com.android.systemui.screenshot.scroll.LongScreenshotData r1 = com.android.systemui.screenshot.scroll.ScrollCaptureExecutor.access$getLongScreenshotHolder$p(r3)
            com.android.systemui.screenshot.scroll.ScrollCaptureExecutor$executeBatchScrollCapture$1$1$1$1 r2 = new com.android.systemui.screenshot.scroll.ScrollCaptureExecutor$executeBatchScrollCapture$1$1$1$1
            r2.<init>()
            r2.$transition = r7
            r2.$it = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r1.setTransitionDestinationCallback(r2)
            r5.run()
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.scroll.ScrollCaptureExecutor$executeBatchScrollCapture$1$1.run():void");
    }
}
