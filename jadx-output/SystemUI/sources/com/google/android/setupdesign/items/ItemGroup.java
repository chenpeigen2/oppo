package com.google.android.setupdesign.items;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.google.android.setupdesign.items.ItemHierarchy;
import com.google.android.setupdesign.items.ItemInflater;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ItemGroup extends AbstractItemHierarchy implements ItemInflater.ItemParent, ItemHierarchy.Observer {
    public final List children;
    public int count;
    public boolean dirty;
    public final SparseIntArray hierarchyStart;

    public ItemGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.children = new ArrayList();
        this.hierarchyStart = new SparseIntArray();
        this.count = 0;
        this.dirty = false;
    }

    @Override // com.google.android.setupdesign.items.ItemInflater.ItemParent
    public void addChild(ItemHierarchy itemHierarchy) {
        this.dirty = true;
        this.children.add(itemHierarchy);
        AbstractItemHierarchy abstractItemHierarchy = (AbstractItemHierarchy) itemHierarchy;
        abstractItemHierarchy.observers.add(this);
        int count = abstractItemHierarchy.getCount();
        if (count > 0) {
            notifyItemRangeInserted(getChildPosition(abstractItemHierarchy), count);
        }
    }

    public final int getChildPosition(ItemHierarchy itemHierarchy) {
        ArrayList arrayList = (ArrayList) this.children;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            if (arrayList.get(i) == itemHierarchy) {
                break;
            }
            i++;
        }
        updateDataIfNeeded();
        if (i == -1) {
            return -1;
        }
        int size2 = ((ArrayList) this.children).size();
        int i2 = -1;
        while (i2 < 0 && i < size2) {
            i2 = this.hierarchyStart.get(i, -1);
            i++;
        }
        return i2 < 0 ? getCount() : i2;
    }

    @Override // com.google.android.setupdesign.items.AbstractItemHierarchy, com.google.android.setupdesign.items.ItemHierarchy
    public int getCount() {
        updateDataIfNeeded();
        return this.count;
    }

    @Override // com.google.android.setupdesign.items.ItemHierarchy
    public final IItem getItemAt(int i) {
        int iKeyAt;
        updateDataIfNeeded();
        if (i < 0 || i >= this.count) {
            EmptyList$$ExternalSyntheticBUOutline0.m(Fragment$5$$ExternalSyntheticOutline0.m(new StringBuilder("size="), this.count, i, "; index="));
            return null;
        }
        SparseIntArray sparseIntArray = this.hierarchyStart;
        int size = sparseIntArray.size() - 1;
        int i2 = 0;
        while (true) {
            if (i2 <= size) {
                int i3 = (i2 + size) >>> 1;
                int iValueAt = sparseIntArray.valueAt(i3);
                if (iValueAt >= i) {
                    if (iValueAt <= i) {
                        iKeyAt = sparseIntArray.keyAt(i3);
                        break;
                    }
                    size = i3 - 1;
                } else {
                    i2 = i3 + 1;
                }
            } else {
                iKeyAt = sparseIntArray.keyAt(i2 - 1);
                break;
            }
        }
        if (iKeyAt >= 0) {
            return ((ItemHierarchy) ((ArrayList) this.children).get(iKeyAt)).getItemAt(i - this.hierarchyStart.get(iKeyAt));
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Cannot have item start index < 0");
        return null;
    }

    @Override // com.google.android.setupdesign.items.ItemHierarchy.Observer
    public final void onChanged$8() {
        this.dirty = true;
        notifyChanged();
    }

    @Override // com.google.android.setupdesign.items.ItemHierarchy.Observer
    public final void onItemRangeChanged(AbstractItemHierarchy abstractItemHierarchy, int i) {
        int childPosition = getChildPosition(abstractItemHierarchy);
        if (childPosition >= 0) {
            notifyItemRangeChanged(childPosition + i, 1);
            return;
        }
        Log.e("ItemGroup", "Unexpected child change " + abstractItemHierarchy);
    }

    @Override // com.google.android.setupdesign.items.ItemHierarchy.Observer
    public void onItemRangeInserted(AbstractItemHierarchy abstractItemHierarchy, int i, int i2) {
        this.dirty = true;
        int childPosition = getChildPosition(abstractItemHierarchy);
        if (childPosition >= 0) {
            notifyItemRangeInserted(childPosition + i, i2);
            return;
        }
        Log.e("ItemGroup", "Unexpected child insert " + abstractItemHierarchy);
    }

    @Override // com.google.android.setupdesign.items.ItemHierarchy.Observer
    public void onItemRangeRemoved(AbstractItemHierarchy abstractItemHierarchy, int i) {
        this.dirty = true;
        int childPosition = getChildPosition(abstractItemHierarchy);
        if (childPosition >= 0) {
            notifyItemRangeRemoved(childPosition + i, 1);
            return;
        }
        Log.e("ItemGroup", "Unexpected child remove " + abstractItemHierarchy);
    }

    public final void updateDataIfNeeded() {
        if (this.dirty) {
            this.count = 0;
            this.hierarchyStart.clear();
            for (int i = 0; i < ((ArrayList) this.children).size(); i++) {
                ItemHierarchy itemHierarchy = (ItemHierarchy) ((ArrayList) this.children).get(i);
                if (itemHierarchy.getCount() > 0) {
                    this.hierarchyStart.put(i, this.count);
                }
                this.count = itemHierarchy.getCount() + this.count;
            }
            this.dirty = false;
        }
    }
}
