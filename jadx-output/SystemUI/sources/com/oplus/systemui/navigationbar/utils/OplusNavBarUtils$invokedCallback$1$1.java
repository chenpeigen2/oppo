package com.oplus.systemui.navigationbar.utils;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusNavBarUtils$invokedCallback$1$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ View $it;
    public /* synthetic */ OnBackInvokedCallback $onBackInvokedCallback;
    public /* synthetic */ OnBackInvokedDispatcher $onBackInvokedDispatcher;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.$onBackInvokedDispatcher;
        if (onBackInvokedDispatcher != null) {
            onBackInvokedDispatcher.registerOnBackInvokedCallback(0, this.$onBackInvokedCallback);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.$it.removeOnAttachStateChangeListener(this);
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.$onBackInvokedDispatcher;
        if (onBackInvokedDispatcher != null) {
            onBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.$onBackInvokedCallback);
        }
    }
}
