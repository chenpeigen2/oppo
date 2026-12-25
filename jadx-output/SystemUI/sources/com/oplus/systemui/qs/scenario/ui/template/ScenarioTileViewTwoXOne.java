package com.oplus.systemui.qs.scenario.ui.template;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.oplus.systemui.qs.base.res.SepQSResPool;
import com.oplus.systemui.qs.base.res.drawable.TileDrawableWrapper;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplus.systemui.qs.base.tile.PressFeedbackHelper;
import com.oplus.systemui.qs.slider.detail.tile.QsDetailTile;
import com.oplusos.systemui.common.outline.CornerOutlineProvider;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ScenarioTileViewTwoXOne extends ScenarioTileViewBase {
    private TileDrawableWrapper _highLightDrawableBg;
    private View labelContainer;
    private final ImageView tileBg;

    public ScenarioTileViewTwoXOne(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.labelContainer = findViewById(R.id.label_container);
        ImageView imageView = (ImageView) findViewById(R.id.tile_bg);
        this.tileBg = imageView;
        getIvBg().setBackground(getBgDrawable());
        if (imageView != null) {
            imageView.setBackground(getHighLightDrawableBg());
        }
        onOutlineUpdate();
        onDrawableUpdate();
    }

    public final TileDrawableWrapper getHighLightDrawableBg() {
        TileDrawableWrapper tileDrawableWrapper = this._highLightDrawableBg;
        if (tileDrawableWrapper != null) {
            return tileDrawableWrapper;
        }
        TileDrawableWrapper tileDrawableWrapper2 = new TileDrawableWrapper(null);
        this._highLightDrawableBg = tileDrawableWrapper2;
        return tileDrawableWrapper2;
    }

    public final ImageView getTileBg() {
        return this.tileBg;
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileBaseView, com.oplus.systemui.qs.slider.detail.widget.QsDetailTileView
    public void init(QsDetailTile qsDetailTile) {
        super.init(qsDetailTile);
        View viewFindViewById = this.labelContainer.findViewById(R.id.tile_label);
        viewFindViewById.setClickable(false);
        viewFindViewById.setLongClickable(false);
        View viewFindViewById2 = this.labelContainer.findViewById(R.id.tile_label_desc);
        viewFindViewById2.setClickable(false);
        viewFindViewById2.setLongClickable(false);
        Expandable expandableFromView = Expandable.Companion.fromView(this.labelContainer);
        ScenarioTileViewTwoXOne$init$secondClickTileListener$1 scenarioTileViewTwoXOne$init$secondClickTileListener$1 = new ScenarioTileViewTwoXOne$init$secondClickTileListener$1();
        scenarioTileViewTwoXOne$init$secondClickTileListener$1.$tile = qsDetailTile;
        scenarioTileViewTwoXOne$init$secondClickTileListener$1.$expandable = expandableFromView;
        VarHandle.storeStoreFence();
        ScenarioTileViewTwoXOne$init$longClickTileListener$1 scenarioTileViewTwoXOne$init$longClickTileListener$1 = new ScenarioTileViewTwoXOne$init$longClickTileListener$1();
        scenarioTileViewTwoXOne$init$longClickTileListener$1.$tile = qsDetailTile;
        scenarioTileViewTwoXOne$init$longClickTileListener$1.$expandable = expandableFromView;
        VarHandle.storeStoreFence();
        PressFeedbackHelper.attachPressFeedback(this.labelContainer, getPressFeedback());
        this.labelContainer.setOnClickListener(scenarioTileViewTwoXOne$init$secondClickTileListener$1);
        this.labelContainer.setOnLongClickListener(scenarioTileViewTwoXOne$init$longClickTileListener$1);
    }

    @Override // com.oplus.systemui.qs.scenario.ui.template.ScenarioTileViewBase, com.oplus.systemui.qs.slider.detail.widget.QsDetailTileView
    public final void onDrawableUpdate() {
        TileDrawableWrapper bgDrawable = getBgDrawable();
        SepQSResPool sepQSResPool = SepQSResPool.INSTANCE;
        bgDrawable.setDrawable(QSDrawableBuilder.build$default((QSDrawableBuilder) sepQSResPool.getScenarioHighlightTileIconDrawable().getValue(), getIvBg(), true, 4));
        ImageView imageView = this.tileBg;
        if (imageView != null) {
            getHighLightDrawableBg().setDrawable(QSDrawableBuilder.build$default((QSDrawableBuilder) sepQSResPool.getScenarioHighlightTileViewDrawable().getValue(), imageView, true, 4));
        }
    }

    @Override // com.oplus.systemui.qs.scenario.ui.template.ScenarioTileViewBase, com.oplus.systemui.qs.slider.detail.widget.QsDetailTileView
    public void onOutlineUpdate() {
        TileDrawableWrapper bgDrawable = getBgDrawable();
        SepQSResPool sepQSResPool = SepQSResPool.INSTANCE;
        bgDrawable.setPathProvider((CornerOutlineProvider) sepQSResPool.getTileOutline().getValue());
        getHighLightDrawableBg().setPathProvider((CornerOutlineProvider) sepQSResPool.getHighLightTileOutline().getValue());
    }

    public ScenarioTileViewTwoXOne(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public /* synthetic */ ScenarioTileViewTwoXOne(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, R.layout.scenario_layout_tile_2x1);
    }

    public ScenarioTileViewTwoXOne(Context context) {
        this(context, null, 6, 0);
    }
}
