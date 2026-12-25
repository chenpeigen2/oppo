package com.oplus.systemui.statusbar.seeding;

import android.view.ViewGroup;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IScaledAncestorView {
    default void addScaleChangedListener(ScaleChangedListener scaleChangedListener) {
    }

    DIRECTION getPivotXDirection();

    boolean getScaleAnimateEnable();

    List<ScaleChangedListener> getScaleChangedListeners();

    float getScaleFraction(boolean z);

    ViewGroup getScaledAncestorView();

    default void removeScaleChangedListener(ScaleChangedListener scaleChangedListener) {
    }

    void setScaleAnimateEnable(boolean z);

    void setScaleChangedListeners(List<ScaleChangedListener> list);
}
