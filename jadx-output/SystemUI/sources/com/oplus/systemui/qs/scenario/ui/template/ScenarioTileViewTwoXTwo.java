package com.oplus.systemui.qs.scenario.ui.template;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.R;
import com.oplus.systemui.qs.base.res.SepQSResPool;
import com.oplus.systemui.qs.base.res.drawable.TileDrawableWrapper;
import com.oplusos.systemui.common.outline.CornerOutlineProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileViewTwoXTwo extends ScenarioTileViewTwoXOne {
    public ScenarioTileViewTwoXTwo(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.qs_scenario_tile_label_padding_start);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.qs_scenario_tile_padding_bottom);
        View viewFindViewById = findViewById(R.id.label_container);
        if (viewFindViewById != null) {
            viewFindViewById.setPaddingRelative(dimensionPixelSize, 0, 0, dimensionPixelSize2);
        }
    }

    @Override // com.oplus.systemui.qs.scenario.ui.template.ScenarioTileViewTwoXOne, com.oplus.systemui.qs.scenario.ui.template.ScenarioTileViewBase, com.oplus.systemui.qs.slider.detail.widget.QsDetailTileView
    public final void onOutlineUpdate() {
        TileDrawableWrapper bgDrawable = getBgDrawable();
        SepQSResPool sepQSResPool = SepQSResPool.INSTANCE;
        bgDrawable.setPathProvider((CornerOutlineProvider) sepQSResPool.getTileOutline().getValue());
        getHighLightDrawableBg().setPathProvider((CornerOutlineProvider) sepQSResPool.getMediaPanelOutline().getValue());
    }

    public ScenarioTileViewTwoXTwo(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public /* synthetic */ ScenarioTileViewTwoXTwo(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, R.layout.scenario_layout_tile_2x2);
    }

    public ScenarioTileViewTwoXTwo(Context context) {
        this(context, null, 6, 0);
    }
}
