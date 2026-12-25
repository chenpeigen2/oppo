package com.oplus.systemui.qs.scenario.ui.template;

import android.content.Context;
import android.util.AttributeSet;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileViewOneXOne extends ScenarioTileViewBase {
    public /* synthetic */ ScenarioTileViewOneXOne(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, R.layout.scenario_layout_tile_1x1);
    }

    @Override // com.oplus.systemui.qs.scenario.ui.template.ScenarioTileViewBase
    public int getSecondLabelHiddenVisibility() {
        return 8;
    }

    @Override // com.oplus.systemui.qs.scenario.ui.template.ScenarioTileViewBase
    public boolean shouldShowSecondLabel(QSTile.State state) {
        return false;
    }

    public ScenarioTileViewOneXOne(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public ScenarioTileViewOneXOne(Context context) {
        this(context, null, 6, 0);
    }

    public ScenarioTileViewOneXOne(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setSecondLabelVisibility(8);
    }
}
