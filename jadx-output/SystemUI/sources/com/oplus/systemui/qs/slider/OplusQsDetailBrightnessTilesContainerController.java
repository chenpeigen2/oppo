package com.oplus.systemui.qs.slider;

import android.widget.RelativeLayout;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.brightness.IBrightnessSliderController;
import com.oplus.systemui.qs.slider.detail.data.OplusQsSliderDetailTileRepository;
import com.oplus.systemui.qs.slider.detail.tile.QsDetailTile;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDetailBrightnessTilesContainerController extends OplusQsDetailTilesContainerController {
    private final IBrightnessSliderController fromSliderController;
    private final IBrightnessSliderController qsBrightnessDetailSliderController;

    public OplusQsDetailBrightnessTilesContainerController(OplusQsDetailTilesContainer oplusQsDetailTilesContainer, RelativeLayout relativeLayout, int i, OplusQsSliderDetailTileRepository oplusQsSliderDetailTileRepository, IBrightnessSliderController iBrightnessSliderController, IBrightnessSliderController iBrightnessSliderController2) {
        super(oplusQsDetailTilesContainer, relativeLayout, i, oplusQsSliderDetailTileRepository);
        this.qsBrightnessDetailSliderController = iBrightnessSliderController;
        this.fromSliderController = iBrightnessSliderController2;
    }

    @Override // com.oplus.systemui.qs.slider.OplusQsDetailTilesContainerController
    public void handleClickTile(QsDetailTile qsDetailTile, QSTile.State state) {
        super.handleClickTile(qsDetailTile, state);
        if (Intrinsics.areEqual(state != null ? state.spec : null, "autobrightness")) {
            IBrightnessSliderController iBrightnessSliderController = this.fromSliderController;
            if (iBrightnessSliderController != null) {
                iBrightnessSliderController.stopPhysicsMove();
            }
            IBrightnessSliderController iBrightnessSliderController2 = this.qsBrightnessDetailSliderController;
            if (iBrightnessSliderController2 != null) {
                iBrightnessSliderController2.stopPhysicsMove();
            }
        }
    }
}
