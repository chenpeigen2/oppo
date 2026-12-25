package com.google.android.setupdesign.items;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.setupdesign.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SectionItem extends ItemGroup {
    public final SectionHeaderItem header;

    public SectionItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudSectionItem);
        CharSequence text = typedArrayObtainStyledAttributes.getText(0);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        SectionHeaderItem sectionHeaderItem = new SectionHeaderItem();
        this.header = sectionHeaderItem;
        sectionHeaderItem.setTitle(text);
        sectionHeaderItem.setVisible(false);
        sectionHeaderItem.setTitleColor(color);
        addChild(sectionHeaderItem);
    }

    @Override // com.google.android.setupdesign.items.ItemGroup, com.google.android.setupdesign.items.ItemInflater.ItemParent
    public final void addChild(ItemHierarchy itemHierarchy) {
        super.addChild(itemHierarchy);
        refreshHeader();
    }

    public Item getHeader() {
        return this.header;
    }

    @Override // com.google.android.setupdesign.items.ItemGroup, com.google.android.setupdesign.items.ItemHierarchy.Observer
    public final void onItemRangeInserted(AbstractItemHierarchy abstractItemHierarchy, int i, int i2) {
        super.onItemRangeInserted(abstractItemHierarchy, i, i2);
        refreshHeader();
    }

    @Override // com.google.android.setupdesign.items.ItemGroup, com.google.android.setupdesign.items.ItemHierarchy.Observer
    public final void onItemRangeRemoved(AbstractItemHierarchy abstractItemHierarchy, int i) {
        super.onItemRangeRemoved(abstractItemHierarchy, i);
        refreshHeader();
    }

    public final void refreshHeader() {
        SectionHeaderItem sectionHeaderItem = this.header;
        if (sectionHeaderItem.visible) {
            if (getCount() == 1) {
                sectionHeaderItem.setVisible(false);
            }
        } else {
            if (getCount() <= 0 || sectionHeaderItem.getTitle() == null) {
                return;
            }
            sectionHeaderItem.setVisible(true);
        }
    }

    public void setHeaderTitle(CharSequence charSequence) {
        this.header.setTitle(charSequence);
        refreshHeader();
    }
}
