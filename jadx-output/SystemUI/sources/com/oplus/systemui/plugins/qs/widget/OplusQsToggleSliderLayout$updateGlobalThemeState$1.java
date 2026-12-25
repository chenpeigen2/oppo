package com.oplus.systemui.plugins.qs.widget;

import com.oplus.systemui.plugins.qs.widget.OplusQsToggleSliderLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsToggleSliderLayout$updateGlobalThemeState$1 implements Runnable {
    public /* synthetic */ boolean $goingToEditMode;
    public /* synthetic */ OplusQsToggleSliderLayout this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusQsToggleSliderLayout oplusQsToggleSliderLayout = this.this$0;
        boolean z = this.$goingToEditMode;
        float f = z ? 0.0f : 1.0f;
        OplusQsToggleSliderLayout.Companion companion = OplusQsToggleSliderLayout.Companion;
        oplusQsToggleSliderLayout.startTransition(f, z);
    }
}
