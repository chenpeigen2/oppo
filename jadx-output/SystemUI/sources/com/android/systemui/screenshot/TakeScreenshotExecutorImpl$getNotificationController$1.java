package com.android.systemui.screenshot;

import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TakeScreenshotExecutorImpl$getNotificationController$1 implements Function {
    public /* synthetic */ int $id;
    public /* synthetic */ TakeScreenshotExecutorImpl this$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return this.this$0.screenshotNotificationControllerFactory.create(this.$id);
    }
}
