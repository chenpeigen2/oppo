package com.android.systemui.screenshot.scroll;

import android.view.ScrollCaptureResponse;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScrollCaptureExecutor$requestScrollCapture$scrollRequest$1$1 implements Runnable {
    public /* synthetic */ Function1 $callback;
    public /* synthetic */ CallbackToFutureAdapter.SafeFuture $this_apply;
    public /* synthetic */ ScrollCaptureExecutor this$0;

    @Override // java.lang.Runnable
    public final void run() throws ExecutionException, InterruptedException {
        ScrollCaptureResponse scrollCaptureResponseAccess$onScrollCaptureResponseReady = ScrollCaptureExecutor.access$onScrollCaptureResponseReady(this.this$0, this.$this_apply);
        if (scrollCaptureResponseAccess$onScrollCaptureResponseReady != null) {
            this.$callback.invoke(scrollCaptureResponseAccess$onScrollCaptureResponseReady);
        }
    }
}
