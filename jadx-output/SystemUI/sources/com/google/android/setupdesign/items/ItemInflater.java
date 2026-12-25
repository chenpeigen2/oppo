package com.google.android.setupdesign.items;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ItemInflater extends ReflectionInflater {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ItemParent {
        void addChild(ItemHierarchy itemHierarchy);
    }

    public ItemInflater(Context context) {
        this.resources = context.getResources();
        this.tempConstructorArgs = new Object[2];
        this.context = context;
        setDefaultPackage(Item.class.getPackage().getName() + ".");
    }
}
