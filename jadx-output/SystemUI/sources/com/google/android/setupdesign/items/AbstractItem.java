package com.google.android.setupdesign.items;

import android.content.Context;
import android.util.AttributeSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class AbstractItem extends AbstractItemHierarchy implements IItem {
    public AbstractItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.setupdesign.items.AbstractItemHierarchy, com.google.android.setupdesign.items.ItemHierarchy
    public int getCount() {
        return 1;
    }

    @Override // com.google.android.setupdesign.items.ItemHierarchy
    public final IItem getItemAt(int i) {
        return this;
    }

    @Override // com.google.android.setupdesign.items.IItem
    public abstract /* synthetic */ int getLayoutResource();

    public final void notifyItemChanged() {
        notifyItemRangeChanged(0, 1);
    }
}
