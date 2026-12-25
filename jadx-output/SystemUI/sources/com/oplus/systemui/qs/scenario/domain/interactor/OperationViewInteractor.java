package com.oplus.systemui.qs.scenario.domain.interactor;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.android.systemui.R;
import com.oplus.systemui.qs.scenario.domain.model.ScenarioTileTemplateResolver;
import com.oplus.systemui.qs.scenario.domain.tile.ScenarioDetailTile;
import com.oplus.systemui.qs.scenario.ui.template.ScenarioTileAdapter;
import com.oplus.systemui.qs.scenario.ui.template.ScenarioTileGridSizeManager;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OperationViewInteractor {
    public final View createDialogView(Context context, List<ScenarioDetailTile> list) throws Resources.NotFoundException {
        ScenarioTileAdapter scenarioTileAdapter = new ScenarioTileAdapter(ScenarioTileGridSizeManager.INSTANCE.create(context));
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.scenario_template_layout_padding_horizontal);
        if (list == null) {
            return null;
        }
        COUIRecyclerView cOUIRecyclerView = new COUIRecyclerView(context);
        cOUIRecyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        cOUIRecyclerView.setOverScrollMode(0);
        cOUIRecyclerView.setLayoutManager(new OperationViewInteractor$createTileTemplateView$1$1(context));
        cOUIRecyclerView.setPaddingRelative(dimensionPixelSize, 0, dimensionPixelSize, 0);
        cOUIRecyclerView.setItemAnimator(null);
        cOUIRecyclerView.setClipChildren(false);
        cOUIRecyclerView.setClipToPadding(false);
        cOUIRecyclerView.setAdapter(scenarioTileAdapter);
        scenarioTileAdapter.submitList(ScenarioTileTemplateResolver.INSTANCE.resolve(list));
        return cOUIRecyclerView;
    }
}
