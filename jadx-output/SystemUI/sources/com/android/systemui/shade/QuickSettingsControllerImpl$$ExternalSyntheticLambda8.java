package com.android.systemui.shade;

import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.scene.ui.composable.SceneContainerTransitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsControllerImpl$$ExternalSyntheticLambda8 implements Runnable {
    public /* synthetic */ QuickSettingsControllerImpl f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.f$0;
        boolean z = this.f$1;
        InteractionJankMonitor interactionJankMonitor = (InteractionJankMonitor) quickSettingsControllerImpl.mInteractionJankMonitorLazy.get();
        if (interactionJankMonitor == null) {
            return;
        }
        interactionJankMonitor.begin(InteractionJankMonitor.Configuration.Builder.withView(0, quickSettingsControllerImpl.mPanelView).setTag(z ? SceneContainerTransitions.TAG_EXPAND : SceneContainerTransitions.TAG_COLLAPSE));
    }
}
