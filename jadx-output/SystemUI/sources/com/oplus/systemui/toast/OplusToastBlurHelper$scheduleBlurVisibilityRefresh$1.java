package com.oplus.systemui.toast;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusToastBlurHelper$scheduleBlurVisibilityRefresh$1 implements Runnable {
    public /* synthetic */ View $view;
    public /* synthetic */ OplusToastBlurHelper this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ViewBlurProxy viewBlurProxy;
        View view = this.$view;
        Drawable background = view.getBackground();
        AutoBlurDrawable autoBlurDrawable = background instanceof AutoBlurDrawable ? (AutoBlurDrawable) background : null;
        if (autoBlurDrawable == null || (viewBlurProxy = autoBlurDrawable.getViewBlurProxy()) == null) {
            return;
        }
        viewBlurProxy.onVisibilityAggregated(view.isAttachedToWindow() && view.getWindowVisibility() == 0 && view.isShown());
        view.invalidate();
    }
}
