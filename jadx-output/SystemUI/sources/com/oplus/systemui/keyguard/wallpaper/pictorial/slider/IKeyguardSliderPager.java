package com.oplus.systemui.keyguard.wallpaper.pictorial.slider;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IKeyguardSliderPager {
    void attached();

    void detached();

    int direction();

    View getView();

    void hide();

    void onPageScrollStateChanged(int i);

    void onPageScrolled(float f, int i);

    void onPageSelected(boolean z);

    int pagerType();

    default void setImmersive(boolean z) {
    }

    default void setProcessY(float f) {
    }

    default void setQsExpanded(boolean z) {
    }

    void show();
}
