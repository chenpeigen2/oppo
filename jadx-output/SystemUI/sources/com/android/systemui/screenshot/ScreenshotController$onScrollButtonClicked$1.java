package com.android.systemui.screenshot;

import android.net.Uri;
import android.os.UserHandle;
import android.view.ScrollCaptureResponse;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotController$onScrollButtonClicked$1 implements Runnable {
    public /* synthetic */ Uri $originalBitmapUri;
    public /* synthetic */ UserHandle $owner;
    public /* synthetic */ ScrollCaptureResponse $response;
    public /* synthetic */ ScreenshotController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ScreenshotController screenshotController = this.this$0;
        ScrollCaptureResponse scrollCaptureResponse = this.$response;
        ScreenshotController.access$executeBatchScrollCapture(this.$originalBitmapUri, this.$owner, scrollCaptureResponse, screenshotController);
    }
}
