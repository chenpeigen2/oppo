package com.android.systemui.statusbar.events;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface BackgroundAnimatableView {
    default int getChipWidth() {
        return getView().getMeasuredWidth();
    }

    default View getContentView() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    default View getView() {
        return (View) this;
    }

    void setBoundsForAnimation(int i, int i2, int i3, int i4);
}
