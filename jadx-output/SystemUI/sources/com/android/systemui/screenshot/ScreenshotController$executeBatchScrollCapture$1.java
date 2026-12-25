package com.android.systemui.screenshot;

import android.app.ActivityOptions;
import android.content.Intent;
import android.net.Uri;
import android.os.UserHandle;
import java.lang.invoke.VarHandle;
import java.util.UUID;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotController$executeBatchScrollCapture$1 implements Runnable {
    public /* synthetic */ Object $originalBitmapUri;
    public /* synthetic */ UserHandle $owner;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenshotController this$0;

    public /* synthetic */ ScreenshotController$executeBatchScrollCapture$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Intent intentCreateLongScreenshotIntent = this.this$0.actionIntentCreator.createLongScreenshotIntent(this.$owner, (Uri) this.$originalBitmapUri);
                ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                activityOptionsMakeBasic.setLaunchDisplayId(this.this$0.context.getDisplayId());
                this.this$0.context.startActivity(intentCreateLongScreenshotIntent, activityOptionsMakeBasic.toBundle());
                break;
            case 1:
                ScreenshotController.access$requestScrollCapture(this.this$0, (UUID) this.$originalBitmapUri, this.$owner);
                break;
            default:
                ScreenshotController.access$requestScrollCapture(this.this$0, (UUID) this.$originalBitmapUri, this.$owner);
                ScreenshotWindow screenshotWindow = this.this$0.window;
                ScreenshotController screenshotController = this.this$0;
                UUID uuid = (UUID) this.$originalBitmapUri;
                UserHandle userHandle = this.$owner;
                ScreenshotController$enqueueScrollCaptureRequest$1$1 screenshotController$enqueueScrollCaptureRequest$1$1 = new ScreenshotController$enqueueScrollCaptureRequest$1$1();
                screenshotController$enqueueScrollCaptureRequest$1$1.this$0 = screenshotController;
                screenshotController$enqueueScrollCaptureRequest$1$1.$requestId = uuid;
                screenshotController$enqueueScrollCaptureRequest$1$1.$owner = userHandle;
                VarHandle.storeStoreFence();
                screenshotWindow.setActivityConfigCallback(screenshotController$enqueueScrollCaptureRequest$1$1);
                break;
        }
    }
}
