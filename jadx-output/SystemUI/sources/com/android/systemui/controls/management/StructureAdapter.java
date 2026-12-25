package com.android.systemui.controls.management;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.android.systemui.utils.SafeIconLoader;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StructureAdapter extends RecyclerView.Adapter {
    public final int currentUserId;
    private final List<StructureContainer> models;
    private final SafeIconLoader safeIconLoader;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StructureHolder extends RecyclerView.ViewHolder {
        private final ControlAdapter controlAdapter;
        private final RecyclerView recyclerView;

        public StructureHolder(View view, int i, SafeIconLoader safeIconLoader) {
            super(view);
            final RecyclerView recyclerView = (RecyclerView) this.itemView.requireViewById(R.id.listAll);
            this.recyclerView = recyclerView;
            ControlAdapter controlAdapter = new ControlAdapter(this.itemView.getContext().getResources().getFloat(R.dimen.control_card_elevation), i, safeIconLoader);
            this.controlAdapter = controlAdapter;
            int iM = StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(R.dimen.controls_card_margin, this.itemView);
            MarginItemDecorator marginItemDecorator = new MarginItemDecorator(iM, iM);
            final int iFindMaxColumns = ControlAdapter.Companion.findMaxColumns(this.itemView.getResources());
            recyclerView.setAdapter(controlAdapter);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(recyclerView.getContext(), iFindMaxColumns);
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.android.systemui.controls.management.StructureAdapter$StructureHolder$setUpRecyclerView$1$1$1
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i2) {
                    RecyclerView.Adapter adapter = recyclerView.getAdapter();
                    if (adapter == null || adapter.getItemViewType(i2) != 1) {
                        return iFindMaxColumns;
                    }
                    return 1;
                }
            });
            recyclerView.setLayoutManager(gridLayoutManager);
            recyclerView.addItemDecoration(marginItemDecorator);
        }

        public final void bind(ControlsModel controlsModel) {
            this.controlAdapter.changeModel(controlsModel);
        }
    }

    public StructureAdapter(List<StructureContainer> list, int i, SafeIconLoader safeIconLoader) {
        this.models = list;
        this.currentUserId = i;
        this.safeIconLoader = safeIconLoader;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.models.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(StructureHolder structureHolder, int i) {
        structureHolder.bind(this.models.get(i).getModel());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public StructureHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new StructureHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.controls_structure_page, viewGroup, false), this.currentUserId, this.safeIconLoader);
    }
}
