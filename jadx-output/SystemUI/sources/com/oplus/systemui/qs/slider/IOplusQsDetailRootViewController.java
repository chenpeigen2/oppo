package com.oplus.systemui.qs.slider;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IOplusQsDetailRootViewController {
    View generateHookToggleView();

    int getTileType();

    OplusQsDetailTilesContainer getTilesContainer();

    OplusQsDetailToggleSliderLayout getToggleSliderLayout();

    int getToggleViewLayoutId();

    default void onInitFinishInflate() {
    }

    void showDetailData(boolean z);
}
