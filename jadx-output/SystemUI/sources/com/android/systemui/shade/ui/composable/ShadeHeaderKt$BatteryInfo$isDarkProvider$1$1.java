package com.android.systemui.shade.ui.composable;

import android.graphics.Rect;
import com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeHeaderKt$BatteryInfo$isDarkProvider$1$1 implements IsAreaDark {
    public /* synthetic */ boolean $isQuickSettingsDarkTheme;
    public final /* synthetic */ int $r8$classId;

    @Override // com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark
    public final boolean isDarkTheme(Rect rect) {
        switch (this.$r8$classId) {
            case 0:
                return this.$isQuickSettingsDarkTheme;
            case 1:
                return !this.$isQuickSettingsDarkTheme;
            default:
                return this.$isQuickSettingsDarkTheme;
        }
    }
}
