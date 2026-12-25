package com.google.android.setupdesign.items;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface IItem {
    int getLayoutResource();

    boolean isEnabled();

    default boolean isGroupDivider() {
        return this instanceof ButtonItem;
    }

    default boolean isRecyclable() {
        return true;
    }

    void onBindView(View view);
}
