package com.oplus.systemui.scenario.host.impl.domain.widget;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ScenarioLightBackgroundDrawable$attachStateListener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ ScenarioLightBackgroundDrawable this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.this$0.dispose();
    }
}
