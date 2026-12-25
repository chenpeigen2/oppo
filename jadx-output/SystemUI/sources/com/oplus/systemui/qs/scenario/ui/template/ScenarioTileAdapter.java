package com.oplus.systemui.qs.scenario.ui.template;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.controls.management.StructureAdapter$StructureHolder$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.scenario.domain.model.ScenarioTileRenderItem;
import com.oplus.systemui.qs.scenario.domain.model.ScenarioTileSectionColumn;
import com.oplus.systemui.qs.scenario.domain.model.ScenarioTileSpanSize;
import com.oplus.systemui.qs.scenario.domain.model.ScenarioTileTemplateItem;
import com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl;
import com.oplus.systemui.qs.slider.detail.widget.QsDetailTileBaseView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileAdapter extends RecyclerView.Adapter {
    private final ScenarioTileGridMetrics gridMetrics;
    private final List<ScenarioTileRenderItem> items = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SectionViewHolder extends RecyclerView.ViewHolder {
        private ScenarioTileRenderItem boundItem;
        private final ScenarioTileGridMetrics gridMetrics;
        public final int oneXOneTilePaddingBottom;
        private final LinearLayout sectionContainer;
        public final int tilePaddingBottom;
        public final int tilePaddingHorizontal;

        public SectionViewHolder(View view, ScenarioTileGridMetrics scenarioTileGridMetrics) {
            super(view);
            this.gridMetrics = scenarioTileGridMetrics;
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.sectionContainer);
            this.sectionContainer = linearLayout;
            this.tilePaddingHorizontal = StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(R.dimen.qs_scenario_tile_padding_horizontal, view);
            this.tilePaddingBottom = StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(R.dimen.qs_scenario_tile_padding_bottom, view);
            this.oneXOneTilePaddingBottom = StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(R.dimen.qs_scenario_1x1_tile_padding_bottom, view);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
        }

        public final void applySectionMargin(int i, ScenarioTileRenderItem scenarioTileRenderItem) {
            boolean z;
            List<ScenarioTileSectionColumn> columns = scenarioTileRenderItem.getColumns();
            int sectionSpacingPx = 0;
            if ((columns instanceof Collection) && columns.isEmpty()) {
                z = false;
            } else {
                Iterator<T> it = columns.iterator();
                loop0: while (it.hasNext()) {
                    List<ScenarioTileTemplateItem> items = ((ScenarioTileSectionColumn) it.next()).getItems();
                    if (!(items instanceof Collection) || !items.isEmpty()) {
                        Iterator<T> it2 = items.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.areEqual(((ScenarioTileTemplateItem) it2.next()).getSize(), ScenarioTileSpanSize.Companion.getONE_X_ONE())) {
                                z = true;
                                break loop0;
                            }
                        }
                    }
                }
                z = false;
            }
            View view = this.itemView;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            RecyclerView.LayoutParams layoutParams2 = layoutParams instanceof RecyclerView.LayoutParams ? (RecyclerView.LayoutParams) layoutParams : null;
            if (layoutParams2 == null) {
                layoutParams2 = new RecyclerView.LayoutParams(-1, -2);
            }
            if (i > 0 && z) {
                sectionSpacingPx = this.gridMetrics.getSectionSpacingPx();
            }
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = sectionSpacingPx;
            view.setLayoutParams(layoutParams2);
        }

        public final void bind(ScenarioTileRenderItem scenarioTileRenderItem) {
            this.boundItem = scenarioTileRenderItem;
            this.sectionContainer.removeAllViews();
            for (ScenarioTileSectionColumn scenarioTileSectionColumn : scenarioTileRenderItem.getColumns()) {
                LinearLayout linearLayout = new LinearLayout(this.itemView.getContext());
                linearLayout.setOrientation(1);
                ScenarioTileGridMetrics scenarioTileGridMetrics = this.gridMetrics;
                int colSpan = scenarioTileSectionColumn.getColSpan();
                linearLayout.setLayoutParams(new LinearLayout.LayoutParams(colSpan != 1 ? colSpan != 2 ? scenarioTileGridMetrics.width4x1Px : scenarioTileGridMetrics.width2x1Px : scenarioTileGridMetrics.width1x1Px, -2));
                linearLayout.setClipChildren(false);
                linearLayout.setClipToPadding(false);
                for (ScenarioTileTemplateItem scenarioTileTemplateItem : scenarioTileSectionColumn.getItems()) {
                    ScenarioTileSpanSize size = scenarioTileTemplateItem.getSize();
                    ScenarioTileSpanSize.Companion companion = ScenarioTileSpanSize.Companion;
                    QsDetailTileBaseView scenarioTileViewTwoXOne = Intrinsics.areEqual(size, companion.getTWO_X_ONE()) ? new ScenarioTileViewTwoXOne(linearLayout.getContext(), null, 6, 0) : Intrinsics.areEqual(size, companion.getTWO_X_TWO()) ? new ScenarioTileViewTwoXTwo(linearLayout.getContext(), null, 6, 0) : Intrinsics.areEqual(size, companion.getFOUR_X_ONE()) ? new ScenarioTileViewFourXOne(linearLayout.getContext(), null, 6, 0) : new ScenarioTileViewOneXOne(linearLayout.getContext(), null, 6, 0);
                    ((QsDetailTileImpl) scenarioTileTemplateItem.getTile()).removeCallbacks();
                    scenarioTileTemplateItem.getTile().setListening(true);
                    scenarioTileViewTwoXOne.init(scenarioTileTemplateItem.getTile());
                    scenarioTileViewTwoXOne.setLayoutParams(new LinearLayout.LayoutParams(this.gridMetrics.widthFor(scenarioTileTemplateItem.getSize()), this.gridMetrics.heightFor(scenarioTileTemplateItem.getSize())));
                    int i = Intrinsics.areEqual(scenarioTileTemplateItem.getSize(), companion.getONE_X_ONE()) ? this.oneXOneTilePaddingBottom : this.tilePaddingBottom;
                    int i2 = this.tilePaddingHorizontal;
                    scenarioTileViewTwoXOne.setPaddingRelative(i2, 0, i2, i);
                    linearLayout.addView(scenarioTileViewTwoXOne);
                }
                this.sectionContainer.addView(linearLayout);
            }
        }

        public final void releaseTiles() {
            List<ScenarioTileSectionColumn> columns;
            ScenarioTileRenderItem scenarioTileRenderItem = this.boundItem;
            if (scenarioTileRenderItem == null || (columns = scenarioTileRenderItem.getColumns()) == null) {
                return;
            }
            Iterator<T> it = columns.iterator();
            while (it.hasNext()) {
                Iterator<T> it2 = ((ScenarioTileSectionColumn) it.next()).getItems().iterator();
                while (it2.hasNext()) {
                    ((QsDetailTileImpl) ((ScenarioTileTemplateItem) it2.next()).getTile()).destroy();
                }
            }
        }
    }

    public ScenarioTileAdapter(ScenarioTileGridMetrics scenarioTileGridMetrics) {
        this.gridMetrics = scenarioTileGridMetrics;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return this.items.get(i).getUniqueId();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(SectionViewHolder sectionViewHolder, int i) {
        sectionViewHolder.applySectionMargin(i, this.items.get(i));
        sectionViewHolder.bind(this.items.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public SectionViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewM = OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.scenario_tile_section, viewGroup, false);
        viewM.getClass();
        return new SectionViewHolder(viewM, this.gridMetrics);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Iterator<T> it = this.items.iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((ScenarioTileRenderItem) it.next()).getColumns().iterator();
            while (it2.hasNext()) {
                Iterator<T> it3 = ((ScenarioTileSectionColumn) it2.next()).getItems().iterator();
                while (it3.hasNext()) {
                    ((QsDetailTileImpl) ((ScenarioTileTemplateItem) it3.next()).getTile()).destroy();
                }
            }
        }
        super.onDetachedFromRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(SectionViewHolder sectionViewHolder) {
        sectionViewHolder.releaseTiles();
        super.onViewDetachedFromWindow((RecyclerView.ViewHolder) sectionViewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(SectionViewHolder sectionViewHolder) {
        sectionViewHolder.releaseTiles();
        super.onViewRecycled((RecyclerView.ViewHolder) sectionViewHolder);
    }

    public final void submitList(List<ScenarioTileRenderItem> list) {
        this.items.clear();
        this.items.addAll(list);
        notifyDataSetChanged();
    }
}
