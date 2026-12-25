package com.android.systemui.screenshot;

import android.view.View;
import android.window.OnBackInvokedDispatcher;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotShelfViewProxy$addPredictiveBackListener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ ScreenshotShelfViewProxy$addPredictiveBackListener$onBackInvokedCallback$1 $onBackInvokedCallback;
    public /* synthetic */ ScreenshotShelfViewProxy this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Reflection.getOrCreateKotlinClass(ScreenshotShelfViewProxy$addPredictiveBackListener$1.class).getSimpleName();
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = this.this$0.getView().findOnBackInvokedDispatcher();
        if (onBackInvokedDispatcherFindOnBackInvokedDispatcher != null) {
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, this.$onBackInvokedCallback);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Reflection.getOrCreateKotlinClass(ScreenshotShelfViewProxy$addPredictiveBackListener$1.class).getSimpleName();
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
        if (onBackInvokedDispatcherFindOnBackInvokedDispatcher != null) {
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.$onBackInvokedCallback);
        }
    }
}
