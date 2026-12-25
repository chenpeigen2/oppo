package com.oplus.systemui.keyguard.customize;

import android.content.res.Configuration;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusGLKgdBottomTipsController$configListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ OplusGLKgdBottomTipsController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController = this.this$0;
        oplusGLKgdBottomTipsController.adjustTipsViewLp();
        oplusGLKgdBottomTipsController.affordanceTipsView.onConfigChanged(configuration);
        if (oplusGLKgdBottomTipsController.isFullyAwake && (configuration == null || oplusGLKgdBottomTipsController.orientation != configuration.orientation || oplusGLKgdBottomTipsController.density != configuration.densityDpi)) {
            OplusGLKgdBottomTipsController.refreshPermanentDisplay$default(oplusGLKgdBottomTipsController, "configChanged", 6);
        }
        oplusGLKgdBottomTipsController.orientation = configuration != null ? configuration.orientation : 0;
        oplusGLKgdBottomTipsController.density = configuration != null ? configuration.densityDpi : 0;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController = this.this$0;
        oplusGLKgdBottomTipsController.affordanceTipsView.setTextColor(oplusGLKgdBottomTipsController.curTextColor);
    }
}
