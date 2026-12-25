package com.oplus.systemui.qs.scenario.domain.animation;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioDialogAnimationManager$special$$inlined$doOnDetach$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ View $this_doOnDetach;
    public /* synthetic */ ScenarioDialogAnimationManager this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.$this_doOnDetach.removeOnAttachStateChangeListener(this);
        this.this$0.configurationController.removeCallback(this.this$0.configChangeCallback);
    }
}
