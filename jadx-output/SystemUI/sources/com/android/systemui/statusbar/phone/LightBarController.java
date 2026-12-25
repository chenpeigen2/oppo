package com.android.systemui.statusbar.phone;

import com.android.internal.colorextraction.ColorExtractor;
import com.android.internal.view.AppearanceRegion;
import com.android.systemui.CoreStartable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface LightBarController extends CoreStartable {
    void customizeStatusBarAppearance(AppearanceRegion appearanceRegion);

    void setDirectReplying(boolean z);

    void setGlobalActionsVisible(boolean z);

    void setNavigationBar(LightBarTransitionsController lightBarTransitionsController);

    void setQsCustomizing(boolean z);

    void setQsExpanded(boolean z);

    void setScrimState(ScrimState scrimState, float f, ColorExtractor.GradientColors gradientColors);

    void setStatusBarAnimateChangeDisabled(boolean z, String str);
}
