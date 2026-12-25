package com.android.systemui.communal.ui.compose;

import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.LowestZIndexContentPicker;
import com.android.systemui.statusbar.pipeline.shared.domain.interactor.StatusBarVisibilityInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Communal$Elements {
    public static final Communal$Elements INSTANCE = new Communal$Elements();
    private static final ElementKey Scrim = new ElementKey("Scrim", null, LowestZIndexContentPicker.INSTANCE, false, 10, null);
    private static final ElementKey Grid = new ElementKey("CommunalContent", null, null, false, 14, null);
    private static final ElementKey LockIcon = new ElementKey("CommunalLockIcon", null, null, false, 14, null);
    private static final ElementKey IndicationArea = new ElementKey("CommunalIndicationArea", null, null, false, 14, null);
    private static final ElementKey StatusBar = new ElementKey(StatusBarVisibilityInteractor.TRACK_GROUP, null, null, false, 14, null);

    public final ElementKey getGrid() {
        return Grid;
    }

    public final ElementKey getIndicationArea() {
        return IndicationArea;
    }

    public final ElementKey getLockIcon() {
        return LockIcon;
    }

    public final ElementKey getScrim() {
        return Scrim;
    }

    public final ElementKey getStatusBar() {
        return StatusBar;
    }
}
