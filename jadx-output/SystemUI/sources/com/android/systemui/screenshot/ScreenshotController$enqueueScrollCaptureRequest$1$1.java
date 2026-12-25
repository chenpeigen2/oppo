package com.android.systemui.screenshot;

import android.animation.Animator;
import android.content.res.Configuration;
import android.os.UserHandle;
import android.view.ViewRootImpl;
import java.lang.invoke.VarHandle;
import java.util.UUID;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotController$enqueueScrollCaptureRequest$1$1 implements ViewRootImpl.ActivityConfigCallback {
    public /* synthetic */ UserHandle $owner;
    public /* synthetic */ UUID $requestId;
    public /* synthetic */ ScreenshotController this$0;

    public final void onConfigurationChanged(Configuration configuration, int i) {
        if (this.this$0.configChanges.applyNewConfig(this.this$0.context.getResources())) {
            this.this$0.actionsController.onScrollChipInvalidated();
            TimeoutHandler timeoutHandler = this.this$0.screenshotHandler;
            ScreenshotController screenshotController = this.this$0;
            UUID uuid = this.$requestId;
            UserHandle userHandle = this.$owner;
            ScreenshotController$executeBatchScrollCapture$1 screenshotController$executeBatchScrollCapture$1 = new ScreenshotController$executeBatchScrollCapture$1(1);
            screenshotController$executeBatchScrollCapture$1.this$0 = screenshotController;
            screenshotController$executeBatchScrollCapture$1.$originalBitmapUri = uuid;
            screenshotController$executeBatchScrollCapture$1.$owner = userHandle;
            VarHandle.storeStoreFence();
            timeoutHandler.postDelayed(screenshotController$executeBatchScrollCapture$1, 150L);
            this.this$0.viewProxy.updateInsets();
            Animator animator = this.this$0.screenshotAnimation;
            if (animator == null || !animator.isRunning()) {
                return;
            }
            animator.end();
        }
    }
}
