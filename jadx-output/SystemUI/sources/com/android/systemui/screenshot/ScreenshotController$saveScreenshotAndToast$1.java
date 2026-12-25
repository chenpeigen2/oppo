package com.android.systemui.screenshot;

import com.android.systemui.screenshot.ImageExporter;
import com.android.systemui.screenshot.ScreenshotController;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotController$saveScreenshotAndToast$1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenshotController this$0;

    public /* synthetic */ ScreenshotController$saveScreenshotAndToast$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                if (((ImageExporter.Result) obj).uri != null) {
                    TimeoutHandler timeoutHandler = this.this$0.screenshotHandler;
                    ScreenshotController screenshotController = this.this$0;
                    ScreenshotController.AnonymousClass1 anonymousClass1 = new ScreenshotController.AnonymousClass1(2);
                    anonymousClass1.this$0 = screenshotController;
                    VarHandle.storeStoreFence();
                    timeoutHandler.post(anonymousClass1);
                    break;
                }
                break;
            default:
                this.this$0.viewProxy.setSavingAnnouncement((String) obj);
                break;
        }
    }
}
