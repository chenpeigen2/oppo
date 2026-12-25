package com.android.systemui.biometrics.ui.binder;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BiometricCustomizedViewBinderKt$width$1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ BiometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0 $function;
    public /* synthetic */ View $this_width;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() throws Resources.NotFoundException {
        if (this.$this_width.getMeasuredWidth() > 0) {
            this.$this_width.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
        this.$function.invoke(Integer.valueOf(this.$this_width.getMeasuredWidth()));
    }
}
