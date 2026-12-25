package com.google.android.setupdesign.items;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface ItemHierarchy {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Observer {
        void onChanged$8();

        void onItemRangeChanged(AbstractItemHierarchy abstractItemHierarchy, int i);

        void onItemRangeInserted(AbstractItemHierarchy abstractItemHierarchy, int i, int i2);

        void onItemRangeRemoved(AbstractItemHierarchy abstractItemHierarchy, int i);
    }

    int getCount();

    IItem getItemAt(int i);
}
