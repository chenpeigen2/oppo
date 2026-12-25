package com.google.android.setupdesign.items;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.setupdesign.DividerItemDecoration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ItemViewHolder extends RecyclerView.ViewHolder implements DividerItemDecoration.DividedViewHolder {
    public boolean isEnabled;
    public IItem item;

    public IItem getItem() {
        return this.item;
    }

    @Override // com.google.android.setupdesign.DividerItemDecoration.DividedViewHolder
    public final boolean isDividerAllowedAbove() {
        IItem iItem = this.item;
        if (!(iItem instanceof SectionHeaderItem)) {
            return this.isEnabled;
        }
        ((SectionHeaderItem) iItem).getClass();
        return false;
    }

    @Override // com.google.android.setupdesign.DividerItemDecoration.DividedViewHolder
    public final boolean isDividerAllowedBelow() {
        IItem iItem = this.item;
        if (!(iItem instanceof SectionHeaderItem)) {
            return this.isEnabled;
        }
        ((SectionHeaderItem) iItem).getClass();
        return false;
    }

    public void setEnabled(boolean z) {
        this.isEnabled = z;
        this.itemView.setClickable(z);
        this.itemView.setEnabled(z);
        this.itemView.setFocusable(z);
    }

    public void setItem(IItem iItem) {
        this.item = iItem;
    }
}
