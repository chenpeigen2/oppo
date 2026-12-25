package com.android.systemui.screenshot;

import android.graphics.Rect;
import com.android.systemui.screenshot.ScreenshotShelfViewProxy;
import com.android.systemui.screenshot.scroll.ScrollCaptureController;
import com.android.systemui.screenshot.scroll.ScrollCaptureExecutor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotController$reloadAssets$1 implements ScrollCaptureExecutor.ScrollTransitionReady, ScreenshotShelfViewProxy.ScreenshotViewCallback {
    public /* synthetic */ ScreenshotController this$0;

    @Override // com.android.systemui.screenshot.scroll.ScrollCaptureExecutor.ScrollTransitionReady
    public void onTransitionReady(Rect rect, Runnable runnable, ScrollCaptureController.LongScreenshot longScreenshot) {
        this.this$0.viewProxy.startLongScreenshotTransition(rect, runnable, longScreenshot);
    }
}
