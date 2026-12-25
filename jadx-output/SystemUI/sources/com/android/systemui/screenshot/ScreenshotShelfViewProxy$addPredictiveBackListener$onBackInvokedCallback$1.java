package com.android.systemui.screenshot;

import android.window.OnBackInvokedCallback;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotShelfViewProxy$addPredictiveBackListener$onBackInvokedCallback$1 implements OnBackInvokedCallback {
    public /* synthetic */ ScreenshotShelfViewProxy$$ExternalSyntheticLambda4 $onDismissRequested;
    public /* synthetic */ ScreenshotShelfViewProxy this$0;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        Reflection.getOrCreateKotlinClass(ScreenshotShelfViewProxy.class).getSimpleName();
        this.$onDismissRequested.invoke(ScreenshotEvent.SCREENSHOT_DISMISSED_OTHER);
    }
}
