package com.oplus.systemui.qs.base.widget;

import com.android.systemui.plugins.qs.QSTile;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface QsViewBackground {
    default Pair<Integer, Integer> getDeformBackgroundColor() {
        return new Pair<>(0, 0);
    }

    default void handleStateChanged(QSTile.State state) {
    }

    default void onBackgroundAttach() {
    }

    default void onBackgroundDetach() {
    }

    default void refreshViewBackground() {
    }

    default void setInDeform(boolean z) {
    }
}
