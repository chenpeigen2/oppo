package com.oplus.systemui.utils;

import android.content.res.Configuration;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusThemeController$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ OplusThemeController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        boolean z;
        int i = configuration.uiMode & 48;
        OplusThemeController oplusThemeController = this.this$0;
        oplusThemeController.setThirdTheme(oplusThemeController.isCustomTheme(oplusThemeController.context));
        if (oplusThemeController.getUiMode() != i) {
            z = oplusThemeController.isThirdTheme;
            oplusThemeController.setUiMode(i);
        } else {
            z = false;
        }
        int themeChanged = oplusThemeController.getThemeChanged(oplusThemeController.context);
        if (oplusThemeController.getThemeChanged() != themeChanged || z) {
            oplusThemeController.setThemeChanged(themeChanged);
            oplusThemeController.notifyThemeChanged();
        }
    }
}
