package com.oplus.systemui.qs.scenario.ui.template;

import android.content.Context;
import com.android.systemui.R;
import com.oplus.systemui.qs.res.domain.util.ResourcesUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileGridSizeManager {
    public static final ScenarioTileGridSizeManager INSTANCE = new ScenarioTileGridSizeManager();

    public final ScenarioTileGridMetrics create(Context context) {
        return new ScenarioTileGridMetrics(ResourcesUtil.lockDpi(context, R.dimen.scenario_tile_grid_spacing_horizontal), ResourcesUtil.lockDpi(context, R.dimen.scenario_tile_grid_item_spacing_vertical), ResourcesUtil.lockDpi(context, R.dimen.scenario_tile_grid_section_spacing_vertical), ResourcesUtil.lockDpi(context, R.dimen.scenario_tile_title_margin_top_1x1), ResourcesUtil.lockDpi(context, R.dimen.scenario_tile_subtitle_margin_top), ResourcesUtil.lockDpi(context, R.dimen.scenario_tile_grid_width_1x1), ResourcesUtil.lockDpi(context, R.dimen.scenario_tile_grid_height_1x1), ResourcesUtil.lockDpi(context, R.dimen.scenario_tile_grid_width_2x1), ResourcesUtil.lockDpi(context, R.dimen.scenario_tile_grid_height_2x1), ResourcesUtil.lockDpi(context, R.dimen.scenario_tile_grid_width_2x2), ResourcesUtil.lockDpi(context, R.dimen.scenario_tile_grid_height_2x2), ResourcesUtil.lockDpi(context, R.dimen.scenario_tile_grid_width_4x1), ResourcesUtil.lockDpi(context, R.dimen.scenario_tile_grid_height_4x1));
    }
}
