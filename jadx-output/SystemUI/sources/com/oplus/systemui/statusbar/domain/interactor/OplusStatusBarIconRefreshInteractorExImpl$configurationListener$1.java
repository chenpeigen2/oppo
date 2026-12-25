package com.oplus.systemui.statusbar.domain.interactor;

import android.content.res.Configuration;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.utils.OplusThemeControllerKt;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusStatusBarIconRefreshInteractorExImpl$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ OplusStatusBarIconRefreshInteractorExImpl this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        boolean zIsOplusCustomTheme;
        int i = configuration.uiMode & 48;
        OplusStatusBarIconRefreshInteractorExImpl oplusStatusBarIconRefreshInteractorExImpl = this.this$0;
        if (oplusStatusBarIconRefreshInteractorExImpl.uiMode != i) {
            zIsOplusCustomTheme = OplusThemeControllerKt.isOplusCustomTheme(configuration);
            oplusStatusBarIconRefreshInteractorExImpl.uiMode = i;
        } else {
            zIsOplusCustomTheme = false;
        }
        int iOplusThirdThemeChange = OplusThemeControllerKt.oplusThirdThemeChange(configuration);
        int i2 = oplusStatusBarIconRefreshInteractorExImpl.oplusThemeChanged;
        if (i2 != iOplusThirdThemeChange || zIsOplusCustomTheme) {
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, "OplusStatusBarIconRefreshInteractorExImpl", TextFieldBuffer$$ExternalSyntheticOutline0.m(i2, iOplusThirdThemeChange, "notifyThemeChanged: oplusThemeChanged=", ", currentThemeChanged="), null, 8);
            oplusStatusBarIconRefreshInteractorExImpl.oplusThemeChanged = iOplusThirdThemeChange;
            ((StatusBarIconControllerImpl) oplusStatusBarIconRefreshInteractorExImpl.statusBarIconController).refreshIconGroupsExcludeKeyGuard(oplusStatusBarIconRefreshInteractorExImpl.displayId);
        }
    }
}
