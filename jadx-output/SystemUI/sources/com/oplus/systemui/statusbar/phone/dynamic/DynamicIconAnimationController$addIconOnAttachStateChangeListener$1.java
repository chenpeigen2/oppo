package com.oplus.systemui.statusbar.phone.dynamic;

import android.view.View;
import com.android.systemui.plugins.DarkIconDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DynamicIconAnimationController$addIconOnAttachStateChangeListener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ DynamicIconAnimationController this$0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        if (view instanceof DarkIconDispatcher.DarkReceiver) {
            this.this$0.darkIconDispatcher.addDarkReceiver((DarkIconDispatcher.DarkReceiver) view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        if (view instanceof DarkIconDispatcher.DarkReceiver) {
            this.this$0.darkIconDispatcher.removeDarkReceiver((DarkIconDispatcher.DarkReceiver) view);
        }
    }
}
