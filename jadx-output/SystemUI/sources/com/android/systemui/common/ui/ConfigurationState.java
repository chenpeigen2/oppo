package com.android.systemui.common.ui;

import android.view.View;
import android.view.ViewGroup;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ConfigurationState {
    Flow getColorAttr(int i, int i2);

    Flow getDimensionPixelOffset(int i);

    Flow getDimensionPixelSize(int i);

    <T extends View> Flow inflateLayout(int i, ViewGroup viewGroup, boolean z);

    <T extends View> Flow inflateLayoutForEmptyShadeView(int i, ViewGroup viewGroup, boolean z);
}
