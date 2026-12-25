package com.oplus.systemui.plugins.qs.animator;

import android.view.View;
import com.oplusos.systemui.common.model.Loc;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface IQSExpandOrCollapseAnimation {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface QSNodeChangeListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface QSNodePageSelectedListener {
    }

    default View getAnimatorView(int i) {
        return null;
    }

    default int getSubSize() {
        return 1;
    }

    boolean isNeedAddResponse();

    void resetNonCurrPageToExpanded();

    default void saveLatestNoEditModeLocList(List<Loc> list) {
    }

    void setCusTranslationY(float f, int i, int i2);

    default void setNodeNumChange(QSNodeChangeListener qSNodeChangeListener) {
    }

    default void setPageSelectedListener(QSNodePageSelectedListener qSNodePageSelectedListener) {
    }

    void updatePivotXY(int i, int i2, boolean z);

    void updateState(int i, int i2, float f, float f2, float f3);
}
