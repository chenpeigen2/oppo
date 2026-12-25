package com.android.systemui.statusbar.phone.domain.interactor;

import android.graphics.Rect;
import com.android.systemui.plugins.DarkIconDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DarkIconInteractor$Companion$toIsAreaDark$2$1 implements IsAreaDark {
    public /* synthetic */ DarkStateWithoutIntensity $darkState;

    @Override // com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark
    public final boolean isDarkTheme(Rect rect) {
        DarkStateWithoutIntensity darkStateWithoutIntensity = this.$darkState;
        if (DarkIconDispatcher.isInAreas(darkStateWithoutIntensity.getDarkIconAreas(), rect)) {
            return darkStateWithoutIntensity.isDarkTheme;
        }
        return true;
    }
}
