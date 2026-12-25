package com.google.android.setupdesign.template;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.template.Mixin;
import com.google.android.setupdesign.DividerItemDecoration;
import com.google.android.setupdesign.GlifRecyclerLayout;
import com.google.android.setupdesign.items.AbstractItemHierarchy;
import com.google.android.setupdesign.items.ItemHierarchy;
import com.google.android.setupdesign.items.RecyclerItemAdapter;
import com.google.android.setupdesign.util.PartnerStyleHelper;
import com.google.android.setupdesign.view.HeaderRecyclerView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RecyclerMixin implements Mixin {
    public Drawable defaultDivider;
    public Drawable divider;
    public DividerItemDecoration dividerDecoration;
    public int dividerInsetEnd;
    public int dividerInsetStart;
    public final View header;
    public final boolean isDividerDisplay;
    public final RecyclerView recyclerView;
    public final GlifRecyclerLayout templateLayout;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RecyclerItemHierarchyObserver implements ItemHierarchy.Observer {
        public /* synthetic */ RecyclerMixin this$0;

        @Override // com.google.android.setupdesign.items.ItemHierarchy.Observer
        public final void onChanged$8() {
        }

        @Override // com.google.android.setupdesign.items.ItemHierarchy.Observer
        public final void onItemRangeChanged(AbstractItemHierarchy abstractItemHierarchy, int i) {
            RecyclerMixin recyclerMixin = this.this$0;
            GlifRecyclerLayout glifRecyclerLayout = recyclerMixin.templateLayout;
            RecyclerView recyclerView = recyclerMixin.getRecyclerView();
            RecyclerMixin$RecyclerItemHierarchyObserver$$ExternalSyntheticLambda0 recyclerMixin$RecyclerItemHierarchyObserver$$ExternalSyntheticLambda0 = new RecyclerMixin$RecyclerItemHierarchyObserver$$ExternalSyntheticLambda0();
            recyclerMixin$RecyclerItemHierarchyObserver$$ExternalSyntheticLambda0.f$0 = glifRecyclerLayout;
            VarHandle.storeStoreFence();
            recyclerView.post(recyclerMixin$RecyclerItemHierarchyObserver$$ExternalSyntheticLambda0);
        }

        @Override // com.google.android.setupdesign.items.ItemHierarchy.Observer
        public final void onItemRangeInserted(AbstractItemHierarchy abstractItemHierarchy, int i, int i2) {
        }

        @Override // com.google.android.setupdesign.items.ItemHierarchy.Observer
        public final void onItemRangeRemoved(AbstractItemHierarchy abstractItemHierarchy, int i) {
        }
    }

    public RecyclerMixin(GlifRecyclerLayout glifRecyclerLayout, RecyclerView recyclerView) throws Resources.NotFoundException {
        this.isDividerDisplay = true;
        this.templateLayout = glifRecyclerLayout;
        this.dividerDecoration = new DividerItemDecoration(glifRecyclerLayout.getContext());
        this.recyclerView = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(glifRecyclerLayout.getContext()));
        if (recyclerView instanceof HeaderRecyclerView) {
            this.header = ((HeaderRecyclerView) recyclerView).getHeader();
        }
        Context context = glifRecyclerLayout.getContext();
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.sudDividerShown, typedValue, true);
        boolean z = typedValue.data != 0;
        if (PartnerStyleHelper.shouldApplyPartnerResource(glifRecyclerLayout)) {
            PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(recyclerView.getContext());
            PartnerConfig partnerConfig = PartnerConfig.CONFIG_ITEMS_DIVIDER_SHOWN;
            if (partnerConfigHelper.isPartnerConfigAvailable(partnerConfig)) {
                z = PartnerConfigHelper.get(recyclerView.getContext()).getBoolean(recyclerView.getContext(), partnerConfig, z);
            }
        }
        this.isDividerDisplay = z;
        if (z) {
            recyclerView.addItemDecoration(this.dividerDecoration);
        }
    }

    public RecyclerView.Adapter getAdapter() {
        RecyclerView.Adapter adapter = this.recyclerView.getAdapter();
        return adapter instanceof HeaderRecyclerView.HeaderAdapter ? ((HeaderRecyclerView.HeaderAdapter) adapter).getWrappedAdapter() : adapter;
    }

    public Drawable getDivider() {
        return this.divider;
    }

    @Deprecated
    public int getDividerInset() {
        return getDividerInsetStart();
    }

    public int getDividerInsetEnd() {
        return this.dividerInsetEnd;
    }

    public int getDividerInsetStart() {
        return this.dividerInsetStart;
    }

    public View getHeader() {
        return this.header;
    }

    public RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public void setAdapter(RecyclerView.Adapter adapter) {
        boolean z = adapter instanceof RecyclerItemAdapter;
        RecyclerView recyclerView = this.recyclerView;
        if (z) {
            RecyclerItemAdapter recyclerItemAdapter = (RecyclerItemAdapter) adapter;
            recyclerItemAdapter.setRecyclerView(recyclerView);
            if (PartnerConfigHelper.isGlifExpressiveEnabled(this.templateLayout.getContext())) {
                RecyclerItemHierarchyObserver recyclerItemHierarchyObserver = new RecyclerItemHierarchyObserver();
                recyclerItemHierarchyObserver.this$0 = this;
                VarHandle.storeStoreFence();
                recyclerItemAdapter.setItemHierarchyObserver(recyclerItemHierarchyObserver);
            }
        }
        recyclerView.setAdapter(adapter);
    }

    @Deprecated
    public void setDividerInset(int i) {
        this.dividerInsetStart = i;
        this.dividerInsetEnd = 0;
        updateDivider();
    }

    public void setDividerItemDecoration(DividerItemDecoration dividerItemDecoration) {
        DividerItemDecoration dividerItemDecoration2 = this.dividerDecoration;
        RecyclerView recyclerView = this.recyclerView;
        recyclerView.removeItemDecoration(dividerItemDecoration2);
        this.dividerDecoration = dividerItemDecoration;
        recyclerView.addItemDecoration(dividerItemDecoration);
        updateDivider();
    }

    public final void updateDivider() {
        GlifRecyclerLayout glifRecyclerLayout = this.templateLayout;
        if (glifRecyclerLayout.isLayoutDirectionResolved()) {
            if (this.defaultDivider == null) {
                this.defaultDivider = this.dividerDecoration.getDivider();
            }
            Drawable drawable = this.defaultDivider;
            int i = this.dividerInsetStart;
            int i2 = this.dividerInsetEnd;
            InsetDrawable insetDrawable = glifRecyclerLayout.getLayoutDirection() == 1 ? new InsetDrawable(drawable, i2, 0, i, 0) : new InsetDrawable(drawable, i, 0, i2, 0);
            this.divider = insetDrawable;
            this.dividerDecoration.setDivider(insetDrawable);
        }
    }
}
