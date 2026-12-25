package com.android.systemui.keyguard.ui.binder;

import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AlternateBouncerViewBinder$removeViewFromWindowManager$1$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ ConstraintLayout $it;
    public /* synthetic */ AlternateBouncerViewBinder this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.$it.removeOnAttachStateChangeListener(this);
        this.$it.removeOnAttachStateChangeListener(this.this$0.onAttachAddBackGestureHandler);
        Log.d("AlternateBouncerViewBinder", "Removing alternate bouncer view on attached");
        ((WindowManager) this.this$0.windowManager.get()).removeView(this.$it);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
