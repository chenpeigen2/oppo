package com.android.systemui.theme;

import android.app.UiModeManager;
import android.content.res.Resources;
import org.json.JSONException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ThemeOverlayController$$ExternalSyntheticLambda0 implements UiModeManager.ContrastChangeListener {
    public /* synthetic */ ThemeOverlayController f$0;

    @Override // android.app.UiModeManager.ContrastChangeListener
    public final void onContrastChanged(float f) throws JSONException, Resources.NotFoundException {
        ThemeOverlayController themeOverlayController = this.f$0;
        themeOverlayController.mContrast = f;
        themeOverlayController.reevaluateSystemTheme(true);
    }
}
