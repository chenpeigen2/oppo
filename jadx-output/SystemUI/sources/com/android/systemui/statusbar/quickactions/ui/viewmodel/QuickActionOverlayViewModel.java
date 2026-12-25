package com.android.systemui.statusbar.quickactions.ui.viewmodel;

import androidx.compose.ui.geometry.Rect;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.quickactions.domain.interactor.QuickActionsInteractor;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionPanelModel;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class QuickActionOverlayViewModel {
    private final QuickActionsInteractor interactor;
    private final ShadeInteractor shadeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        QuickActionOverlayViewModel create();
    }

    public QuickActionOverlayViewModel(QuickActionsInteractor quickActionsInteractor, ShadeInteractor shadeInteractor) {
        this.interactor = quickActionsInteractor;
        this.shadeInteractor = shadeInteractor;
    }

    public final void close() {
        this.interactor.close();
    }

    public final QuickActionPanelModel getActivePanel() {
        return this.interactor.getActivePanel();
    }

    public final void onShadeOverlayBoundsChanged(Rect rect) {
        this.shadeInteractor.setShadeOverlayBounds(rect != null ? new android.graphics.Rect(MathKt.roundToInt(rect.getLeft()), MathKt.roundToInt(rect.getTop()), MathKt.roundToInt(rect.getRight()), MathKt.roundToInt(rect.getBottom())) : null);
    }
}
